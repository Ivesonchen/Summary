import { useEffect, useMemo, useState } from 'react';
import Icon from './Icon';
import { dueAt, isDue, retention, type StudyEntry } from '../lib/study';

/** How the review schedule is bucketed on the timeline. */
type Grain = 'day' | 'week' | 'month';

interface StudyDashboardProps {
  entries: StudyEntry[];
  onOpen: (path: string) => void;
  onRemove: (path: string) => void;
  onReviewNext: () => void;
  onClose: () => void;
}

const GRAINS: { id: Grain; label: string }[] = [
  { id: 'day', label: 'Day' },
  { id: 'week', label: 'Week' },
  { id: 'month', label: 'Month' },
];

const DAY_MS = 24 * 60 * 60 * 1000;
const GRAIN_KEY = 'studyGrain';

/** Accent color for a retention percentage. */
function retentionColor(r: number): string {
  if (r >= 0.7) return 'text-secondary';
  if (r >= 0.4) return 'text-tertiary-fixed-dim';
  return 'text-error';
}

/**
 * Start-of-period timestamp for a due date. One function for all three grains so
 * bucketing and labelling always agree on where a period begins.
 */
function bucketStart(timestamp: number, grain: Grain): number {
  const date = new Date(timestamp);
  date.setHours(0, 0, 0, 0);
  if (grain === 'week') {
    const mondayOffset = (date.getDay() + 6) % 7; // weeks start on Monday
    date.setDate(date.getDate() - mondayOffset);
  } else if (grain === 'month') {
    date.setDate(1);
  }
  return date.getTime();
}

/** Human label for a bucket, using relative wording for the near future. */
function bucketLabel(start: number, grain: Grain, now: number): string {
  const date = new Date(start);
  if (grain === 'month') {
    if (start === bucketStart(now, 'month')) return 'This month';
    return date.toLocaleDateString(undefined, { month: 'long', year: 'numeric' });
  }
  if (grain === 'week') {
    if (start === bucketStart(now, 'week')) return 'This week';
    if (start === bucketStart(now + 7 * DAY_MS, 'week')) return 'Next week';
    const end = new Date(start + 6 * DAY_MS);
    const from = date.toLocaleDateString(undefined, { month: 'short', day: 'numeric' });
    const to = end.toLocaleDateString(undefined, { month: 'short', day: 'numeric' });
    return `${from} – ${to}`;
  }
  if (start === bucketStart(now, 'day')) return 'Today';
  if (start === bucketStart(now + DAY_MS, 'day')) return 'Tomorrow';
  return date.toLocaleDateString(undefined, { weekday: 'short', month: 'short', day: 'numeric' });
}

/**
 * Full-page review schedule: replaces the editor panes so the whole right side
 * shows how much revision is waiting, bucketed by day, week or month.
 */
export default function StudyDashboard({
  entries,
  onOpen,
  onRemove,
  onReviewNext,
  onClose,
}: StudyDashboardProps) {
  const [grain, setGrain] = useState<Grain>(
    () => (localStorage.getItem(GRAIN_KEY) as Grain) || 'day'
  );
  const [expanded, setExpanded] = useState<Record<string, boolean>>({});
  // Retention decays continuously, so refresh the view periodically.
  const [now, setNow] = useState(() => Date.now());

  useEffect(() => {
    const id = setInterval(() => setNow(Date.now()), 60_000);
    return () => clearInterval(id);
  }, []);

  useEffect(() => {
    localStorage.setItem(GRAIN_KEY, grain);
  }, [grain]);

  const { overdue, buckets, dueThisWeek, averageRetention, totalReviews, peakCount } = useMemo(() => {
    const overdueEntries = entries
      .filter((e) => isDue(e, now))
      .sort((a, b) => retention(a, now) - retention(b, now));

    const byBucket = new Map<number, StudyEntry[]>();
    for (const entry of entries) {
      if (isDue(entry, now)) continue;
      const key = bucketStart(dueAt(entry), grain);
      const existing = byBucket.get(key);
      if (existing) existing.push(entry);
      else byBucket.set(key, [entry]);
    }

    const grouped = [...byBucket.entries()]
      .sort((a, b) => a[0] - b[0])
      .map(([start, items]) => ({
        start,
        items: items.sort((a, b) => dueAt(a) - dueAt(b)),
      }));

    const weekAhead = now + 7 * DAY_MS;
    return {
      overdue: overdueEntries,
      buckets: grouped,
      dueThisWeek: entries.filter((e) => dueAt(e) <= weekAhead).length,
      averageRetention: entries.length
        ? entries.reduce((sum, e) => sum + retention(e, now), 0) / entries.length
        : 0,
      totalReviews: entries.reduce((sum, e) => sum + e.reviewCount, 0),
      peakCount: Math.max(overdueEntries.length, ...grouped.map((b) => b.items.length), 1),
    };
  }, [entries, grain, now]);

  // The overdue bucket starts open; scheduled buckets start collapsed.
  const isExpanded = (key: string) => expanded[key] ?? key === 'overdue';
  const toggle = (key: string) =>
    setExpanded((prev) => ({ ...prev, [key]: !isExpanded(key) }));

  const renderProblem = (entry: StudyEntry) => {
    const r = retention(entry, now);
    const due = isDue(entry, now);
    return (
      <div
        key={entry.path}
        onClick={() => onOpen(entry.path)}
        className="group flex items-center gap-xs py-1.5 pl-8 pr-sm cursor-pointer rounded font-code-sm text-code-sm text-on-surface-variant hover:text-on-surface hover:bg-surface-variant/40"
        title={`${entry.path} — reviewed ${entry.reviewCount}×`}
      >
        <Icon name="menu_book" size={14} className="text-outline shrink-0" />
        <span className="truncate flex-1">{entry.title}</span>
        {entry.group != null && (
          <span className="shrink-0 text-[9px] uppercase tracking-wider text-outline">
            group {entry.group}
          </span>
        )}
        <span className="shrink-0 text-[10px] text-outline">{entry.reviewCount}×</span>
        {due ? (
          <span className="shrink-0 px-1.5 py-0.5 rounded-full bg-error/20 text-error text-[9px] font-bold uppercase tracking-wider">
            Due
          </span>
        ) : (
          <span className={`shrink-0 text-[10px] font-bold ${retentionColor(r)}`}>
            {Math.round(r * 100)}%
          </span>
        )}
        <button
          onClick={(ev) => {
            ev.stopPropagation();
            onRemove(entry.path);
          }}
          title="Remove from study set"
          className="shrink-0 text-outline hover:text-error opacity-0 group-hover:opacity-100 transition-opacity"
        >
          <Icon name="close" size={13} />
        </button>
      </div>
    );
  };

  const renderBucket = (key: string, label: string, items: StudyEntry[], accent: boolean) => (
    <div key={key} className="border-b border-outline-variant/40 last:border-b-0">
      <div
        onClick={() => toggle(key)}
        className="flex items-center gap-sm px-md py-2 cursor-pointer hover:bg-surface-variant/30"
      >
        <Icon
          name={isExpanded(key) ? 'expand_more' : 'chevron_right'}
          size={16}
          className="text-outline shrink-0"
        />
        <span
          className={`font-body-sm text-body-sm w-[150px] shrink-0 truncate ${
            accent ? 'text-error font-bold' : 'text-on-surface'
          }`}
        >
          {label}
        </span>
        <div className="flex-1 h-2 rounded-full bg-surface-container-high overflow-hidden min-w-0">
          <div
            className={`h-full rounded-full ${accent ? 'bg-error/70' : 'bg-primary/60'}`}
            style={{ width: `${(items.length / peakCount) * 100}%` }}
          />
        </div>
        <span
          className={`shrink-0 font-code-sm text-code-sm tabular-nums ${
            accent ? 'text-error' : 'text-on-surface-variant'
          }`}
        >
          {items.length} {items.length === 1 ? 'problem' : 'problems'}
        </span>
      </div>
      {isExpanded(key) && <div className="pb-2">{items.map(renderProblem)}</div>}
    </div>
  );

  return (
    <div className="flex-1 flex flex-col min-h-0 bg-surface-container-low overflow-hidden">
      <div className="flex items-center gap-sm px-md py-sm border-b border-outline-variant shrink-0">
        <Icon name="school" size={20} className="text-secondary" />
        <span className="font-headline-sm text-headline-sm text-on-surface">Review Schedule</span>

        <div className="ml-auto flex items-center gap-xs">
          <div className="flex rounded border border-outline-variant overflow-hidden">
            {GRAINS.map((g) => (
              <button
                key={g.id}
                onClick={() => setGrain(g.id)}
                className={`px-3 py-1 font-code-sm text-code-sm transition-colors ${
                  grain === g.id
                    ? 'bg-secondary-container text-on-primary-container'
                    : 'text-on-surface-variant hover:bg-surface-variant/40'
                }`}
              >
                {g.label}
              </button>
            ))}
          </div>
          <button
            onClick={onReviewNext}
            disabled={entries.length === 0}
            title="Open the problem most due for review"
            className="flex items-center gap-xs px-md py-1.5 rounded bg-secondary-container text-on-primary-container hover:opacity-90 font-body-sm text-body-sm disabled:opacity-40 disabled:cursor-not-allowed"
          >
            <Icon name="bolt" size={16} />
            Review Next
          </button>
          <button
            onClick={onClose}
            title="Back to the editor"
            className="text-outline hover:text-on-surface p-1"
            aria-label="Close study dashboard"
          >
            <Icon name="close" size={20} />
          </button>
        </div>
      </div>

      <div className="grid grid-cols-2 md:grid-cols-4 gap-panel-gap p-md bg-outline-variant/30 shrink-0">
        {[
          { label: 'Tracked', value: String(entries.length), tone: 'text-on-surface' },
          { label: 'Due now', value: String(overdue.length), tone: 'text-error' },
          { label: 'Next 7 days', value: String(dueThisWeek), tone: 'text-primary' },
          {
            label: 'Avg retention',
            value: `${Math.round(averageRetention * 100)}%`,
            tone: retentionColor(averageRetention),
          },
        ].map((stat) => (
          <div key={stat.label} className="bg-surface-container rounded p-md">
            <div className="font-label-caps text-[10px] uppercase tracking-wider text-outline">
              {stat.label}
            </div>
            <div className={`font-headline-md text-headline-md font-semibold ${stat.tone}`}>
              {stat.value}
            </div>
          </div>
        ))}
      </div>

      <div className="flex-1 overflow-y-auto custom-scrollbar min-h-0">
        {entries.length === 0 ? (
          <div className="flex flex-col items-center justify-center h-full gap-sm text-outline px-lg text-center">
            <Icon name="school" size={40} className="opacity-40" />
            <p className="font-body-sm text-body-sm">
              Nothing tracked yet. Mark a problem as done to start building your review schedule.
            </p>
          </div>
        ) : (
          <>
            {overdue.length > 0 && renderBucket('overdue', 'Due now', overdue, true)}
            {buckets.map((bucket) =>
              renderBucket(
                String(bucket.start),
                bucketLabel(bucket.start, grain, now),
                bucket.items,
                false
              )
            )}
            {overdue.length === 0 && buckets.length === 0 && (
              <p className="p-lg text-outline font-body-sm text-body-sm">
                Everything is scheduled beyond the horizon — nothing to review.
              </p>
            )}
          </>
        )}
      </div>

      <div className="px-md py-1.5 border-t border-outline-variant font-code-sm text-code-sm text-outline shrink-0">
        {totalReviews} review{totalReviews === 1 ? '' : 's'} logged · scheduled with FSRS at 90% target
        retention
      </div>
    </div>
  );
}
