import { useEffect, useLayoutEffect, useMemo, useRef, useState } from 'react';
import { fetchDoc } from '../lib/api';
import {
  parseRoadmap,
  ROADMAP_DOC,
  roadmapProgress,
  type ProblemTarget,
  type RoadmapProblem,
  type RoadmapSection,
} from '../lib/roadmap';
import type { StudyEntry } from '../lib/study';
import type { ProblemNode } from '../types';
import Icon from './Icon';

interface ArgoPracticeProps {
  problems: ReadonlyMap<string, ProblemNode>;
  treeLoading: boolean;
  treeError: string | null;
  entries: StudyEntry[];
  editorPath: string | null;
  onOpen: (target: ProblemTarget) => void;
}

type DocumentState = { kind: 'loading' } | { kind: 'error'; message: string } | { kind: 'ready'; content: string };

function OverallProgress({ completed, total }: ReturnType<typeof roadmapProgress>) {
  const percent = Math.floor((completed * 1000) / total) / 10;
  return (
    <div className="flex items-center justify-between gap-3" aria-live="polite">
      <div>
        <h2 className="text-sm font-medium text-on-surface-variant">Overall progress</h2>
        <p className="mt-1 flex items-baseline gap-1.5 tabular-nums">
          <strong className="text-2xl tracking-tight text-white">{completed}</strong>
          <span className="text-sm text-on-surface-variant">/ {total} problems</span>
        </p>
      </div>
      <div
        className="relative grid h-16 w-16 place-items-center"
        role="progressbar"
        aria-label="Overall progress"
        aria-valuenow={completed}
        aria-valuemax={total}
      >
        <svg viewBox="0 0 40 40" className="absolute inset-0 -rotate-90" fill="none" strokeWidth="3" aria-hidden="true">
          <circle cx="20" cy="20" r="18" stroke="currentColor" className="text-surface-variant" />
          <circle cx="20" cy="20" r="18" stroke="currentColor" className="text-blue-400" pathLength="100" strokeDasharray={`${percent} 100`} />
        </svg>
        <span className="text-xs font-semibold text-secondary">{percent}%</span>
      </div>
    </div>
  );
}

function SectionSummary({ section }: { section: RoadmapSection }) {
  return (
    <dl className="grid gap-4 rounded-xl border border-outline-variant/50 bg-surface-container-low p-4 sm:grid-cols-2 sm:gap-6 sm:p-5">
      {section.signals && (
        <div>
          <dt className="flex items-center gap-2 text-sm font-semibold text-secondary">
            <Icon name="radar" size={18} /> Signals
          </dt>
          <dd className="mt-1.5 text-sm leading-relaxed text-on-surface-variant">{section.signals}</dd>
        </div>
      )}
      {section.techniques && (
        <div>
          <dt className="flex items-center gap-2 text-sm font-semibold text-teal-300">
            <Icon name="layers" size={18} /> Core techniques
          </dt>
          <dd className="mt-1.5 text-sm leading-relaxed text-on-surface-variant">{section.techniques}</dd>
        </div>
      )}
    </dl>
  );
}

const ordinal = (index: number) => String(index + 1).padStart(2, '0');

export default function ArgoPracticePage({
  problems, treeLoading, treeError, entries, editorPath, onOpen,
}: ArgoPracticeProps) {
  const [doc, setDoc] = useState<DocumentState>({ kind: 'loading' });
  const [chapter, setChapter] = useState(0);
  const [query, setQuery] = useState('');
  const [started, setStarted] = useState(() => new Set<string>());
  const scrollArea = useRef<HTMLDivElement>(null);
  const scrollTop = useRef(0);
  const currentButton = useRef<HTMLButtonElement>(null);
  const returnFocus = useRef<HTMLButtonElement | null>(null);
  const compact = editorPath !== null;

  useEffect(() => {
    let cancelled = false;
    fetchDoc(ROADMAP_DOC)
      .then(({ content }) => {
        if (!cancelled) setDoc({ kind: 'ready', content });
      })
      .catch((error: unknown) => {
        const message = error instanceof Error ? error.message : 'Unable to read the roadmap.';
        if (!cancelled) setDoc({ kind: 'error', message });
      });
    return () => { cancelled = true; };
  }, []);

  const sections = useMemo(
    () => doc.kind === 'ready' && !treeLoading ? parseRoadmap(doc.content, problems) : [],
    [doc, problems, treeLoading]
  );
  const done = useMemo(() => new Set(entries.map((entry) => entry.path)), [entries]);

  useLayoutEffect(() => {
    if (editorPath) {
      returnFocus.current = currentButton.current;
      currentButton.current?.scrollIntoView({ block: 'nearest' });
    } else if (returnFocus.current && scrollArea.current) {
      scrollArea.current.scrollTop = scrollTop.current;
      returnFocus.current.focus({ preventScroll: true });
      returnFocus.current.scrollIntoView({ block: 'nearest' });
      returnFocus.current = null;
    }
  }, [editorPath]);

  if (treeError || doc.kind === 'error') {
    return <p role="alert" className="p-lg text-error">Could not load Argo practice. {doc.kind === 'error' ? doc.message : treeError}</p>;
  }
  if (treeLoading || doc.kind === 'loading') {
    return <p role="status" className="flex items-center gap-2 m-auto text-sm text-secondary">
      <Icon name="progress_activity" size={18} className="animate-spin" /> Loading practice sections...
    </p>;
  }
  const section = sections[chapter];
  if (!section) {
    return <p role="alert" className="p-lg text-error">No practice problems found in {ROADMAP_DOC}.</p>;
  }

  const overall = roadmapProgress(sections, done);
  const progress = sections.map((s) => roadmapProgress([s], done));
  const { completed, total } = progress[chapter];
  const search = query.trim().toLowerCase();
  const visible = section.problems.filter((p) => p.title.toLowerCase().includes(search));
  const next = visible.find((p) => p.target && !done.has(p.path));

  const chooseSection = (index: number) => {
    setChapter(index);
    setQuery('');
    scrollArea.current?.scrollTo({ top: 0 });
  };

  const open = ({ path, target }: RoadmapProblem) => {
    if (!target) return;
    if (!compact) scrollTop.current = scrollArea.current?.scrollTop ?? 0;
    setStarted((previous) => new Set(previous).add(path));
    onOpen(target);
  };

  return (
    <section
      aria-label="Argo practice"
      className={`min-h-0 min-w-0 safe-left safe-bottom ${
        compact ? 'hidden lg:flex w-[clamp(288px,24vw,370px)] shrink-0 border-r border-outline-variant' : 'flex flex-1'
      }`}
    >
      <aside className={`${compact ? 'hidden' : 'hidden lg:flex'} flex-col w-[clamp(282px,24vw,340px)] bg-surface-container-low border-r border-outline-variant/60`}>
        <div className="px-5 py-6 border-b border-outline-variant/60">
          <OverallProgress {...overall} />
        </div>
        <h2 className="px-5 pb-2 pt-5 text-label-caps text-outline uppercase tracking-widest">Sections · {sections.length}</h2>
        <nav aria-label="Roadmap sections" className="overflow-y-auto custom-scrollbar px-2.5 pb-5">
          {sections.map((s, index) => (
            <button
              key={s.title}
              aria-current={chapter === index ? 'true' : undefined}
              onClick={() => chooseSection(index)}
              className={`flex items-center gap-3 px-2.5 py-3 w-full rounded-lg text-left text-sm leading-5 ${
                chapter === index ? 'bg-blue-400/15 text-secondary font-semibold' : 'text-on-surface-variant hover:bg-surface-container-high'
              }`}
            >
              <span className="font-mono text-xs opacity-75">{ordinal(index)}</span>
              <span className="flex-1">{s.title}</span>
              <span className={`font-mono text-xs ${progress[index].completed === progress[index].total ? 'text-teal-300' : 'opacity-80'}`}>
                {progress[index].completed}/{progress[index].total}
              </span>
            </button>
          ))}
        </nav>
      </aside>

      <div ref={scrollArea} className="flex-1 min-w-0 overflow-y-auto custom-scrollbar">
        <div className={compact ? 'p-3' : 'mx-auto max-w-[1080px] px-4 py-5 sm:px-8 sm:py-8 xl:px-12 xl:py-10'}>
          {!compact && (
            <div className="lg:hidden mb-5">
              <OverallProgress {...overall} />
              <select
                aria-label="Choose section"
                value={chapter}
                onChange={(e) => chooseSection(Number(e.target.value))}
                className="mt-4 w-full bg-surface-container border border-outline-variant rounded-lg px-2 py-2 text-sm"
              >
                {sections.map((s, i) => (
                  <option value={i} key={s.title}>{ordinal(i)}. {s.title} ({progress[i].completed}/{progress[i].total})</option>
                ))}
              </select>
            </div>
          )}

          <div className={`flex flex-wrap items-center justify-between gap-3 ${compact ? 'mb-3' : 'mb-5'}`}>
            <div className="min-w-0 flex-1">
              <p className="flex items-center justify-between gap-2 text-label-caps uppercase tracking-widest text-blue-300">
                <span>Section {ordinal(chapter)} of {sections.length}</span>
                {compact && <span className="text-on-surface-variant tracking-normal">{overall.completed}/{overall.total} overall</span>}
              </p>
              <h1 className={`mt-1 font-semibold tracking-tight text-white ${compact ? 'text-lg' : 'text-2xl sm:text-3xl'}`}>
                {section.title}
                {section.translation && !compact && <span lang="zh" className="ml-3 inline-block text-base font-normal tracking-normal text-outline">{section.translation}</span>}
              </h1>
            </div>
            {!compact && next && (
              <button
                onClick={() => open(next)}
                title={next.title}
                className="flex items-center justify-center gap-2 w-full sm:w-auto rounded-lg bg-blue-400 px-4 py-2.5 text-sm font-semibold text-slate-950 transition-colors hover:bg-blue-300"
              >
                {started.has(next.path) ? 'Resume practice' : completed ? 'Continue practice' : 'Start practice'}
                <Icon name="arrow_forward" size={18} />
              </button>
            )}
          </div>
          {!compact && (section.signals || section.techniques) && <SectionSummary section={section} />}

          <div className={`flex flex-wrap items-center justify-between gap-3 ${compact ? '' : 'mt-7'}`}>
            <h2 className="flex items-center gap-2 font-semibold text-on-surface">
              Problems
              <span className="font-normal text-xs text-on-surface-variant tabular-nums" aria-live="polite">
                {completed} / {total} done
              </span>
            </h2>
            {(!compact || query) && (
              <label className="flex items-center gap-2 px-3 py-2 w-full sm:w-auto bg-surface-container-low border border-outline-variant/70 rounded-lg focus-within:border-blue-400">
                <Icon name="search" size={17} className="text-outline" />
                <input
                  value={query}
                  type="search"
                  placeholder="Find in section"
                  aria-label="Find in section"
                  onChange={(e) => setQuery(e.target.value)}
                  className="bg-transparent text-sm outline-none min-w-0 w-full placeholder:text-outline"
                />
              </label>
            )}
          </div>
          <div className="flex gap-0.5 mt-3 mb-4" role="progressbar" aria-label={`${section.title} progress`} aria-valuenow={completed} aria-valuemax={total}>
            {section.problems.map((p) => (
              <span key={p.path} className={`flex-1 h-1 rounded-sm ${
                done.has(p.path) ? 'bg-teal-400' : started.has(p.path) ? 'bg-blue-400' : 'bg-surface-variant'
              }`} />
            ))}
          </div>
          {visible.length === 0 && <p role="status" className="py-6 text-sm text-on-surface-variant">No matching problems in this section.</p>}
          <ol className="divide-y divide-outline-variant/40">
            {visible.map((p, i) => {
              const active = p.path === editorPath;
              const finished = done.has(p.path);
              const touched = started.has(p.path);
              const status = !p.target ? 'Unavailable' : finished ? 'Done' : active ? 'Open' : touched ? 'In progress' : '';
              return (
                <li key={p.path}>
                  {p.topic && p.topic !== visible[i - 1]?.topic && (
                    <h3 className="pb-2 pt-4 text-xs font-semibold text-secondary">{p.topic}</h3>
                  )}
                  <button
                    ref={active ? currentButton : undefined}
                    aria-current={active ? 'true' : undefined}
                    disabled={!p.target}
                    onClick={() => open(p)}
                    className={`group w-full flex items-center gap-3 text-left rounded-lg text-sm disabled:opacity-60 ${
                      compact ? 'px-2 py-3' : 'px-3 py-3.5'
                    } ${active ? 'bg-blue-400/15 text-secondary' : 'hover:bg-surface-container-high/70'}`}
                  >
                    <span aria-hidden="true" className={`flex shrink-0 ${finished ? 'text-teal-300' : touched ? 'text-blue-300' : 'text-outline'}`}>
                      <Icon name={finished ? 'check_circle' : touched ? 'adjust' : 'radio_button_unchecked'} size={18} />
                    </span>
                    <span className="flex-1 break-words min-w-0 font-medium">{p.title}</span>
                    {status && (
                      <span className={`text-xs shrink-0 ${finished ? 'text-teal-300' : 'text-secondary'}`}>{status}</span>
                    )}
                    {p.target && <span aria-hidden="true" className="flex text-outline group-hover:text-secondary">
                      <Icon name={active ? 'code' : 'chevron_right'} size={17} />
                    </span>}
                  </button>
                </li>
              );
            })}
          </ol>
        </div>
      </div>
    </section>
  );
}
