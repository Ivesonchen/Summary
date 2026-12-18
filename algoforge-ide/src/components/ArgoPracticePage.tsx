import { useEffect, useLayoutEffect, useMemo, useRef, useState, type RefObject } from 'react';
import { fetchDoc } from '../lib/api';
import {
  groupCompanyProblems,
  parseRoadmap,
  ROADMAP_DOC,
  roadmapProgress,
  type PracticeGroup,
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

type PracticeView =
  | { kind: 'section'; index: number }
  | { kind: 'directory' }
  | { kind: 'company'; name: string };

function OverallProgress({ completed, total, label }: ReturnType<typeof roadmapProgress> & { label: string }) {
  if (!total) return null;
  const percent = Math.floor((completed * 1000) / total) / 10;
  return (
    <div className="flex items-center justify-between gap-3" aria-live="polite">
      <div>
        <h2 className="text-sm font-medium text-on-surface-variant">{label}</h2>
        <p className="mt-1 flex items-baseline gap-1.5 tabular-nums">
          <strong className="text-2xl tracking-tight text-white">{completed}</strong>
          <span className="text-sm text-on-surface-variant">/ {total} problems</span>
        </p>
      </div>
      <div
        className="relative grid h-16 w-16 place-items-center"
        role="progressbar"
        aria-label={label}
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

function SearchField({ label, value, onChange }: { label: string; value: string; onChange: (value: string) => void }) {
  return (
    <label className="flex items-center gap-2 px-3 py-2 w-full sm:w-auto bg-surface-container-low border border-outline-variant/70 rounded-lg focus-within:border-blue-400">
      <Icon name="search" size={17} className="text-outline" />
      <input
        value={value}
        type="search"
        placeholder={label}
        aria-label={label}
        onChange={(e) => onChange(e.target.value)}
        className="bg-transparent text-sm outline-none min-w-0 w-full placeholder:text-outline"
      />
    </label>
  );
}

interface CompanyDirectoryProps {
  companies: PracticeGroup[];
  done: ReadonlySet<string>;
  query: string;
  onQuery: (query: string) => void;
  onChoose: (company: string) => void;
}

function CompanyDirectory({ companies, done, query, onQuery, onChoose }: CompanyDirectoryProps) {
  const search = query.trim().toLowerCase();
  const matches = companies.filter((company) => company.title.toLowerCase().includes(search));
  return (
    <>
      <div className="flex flex-wrap items-center justify-between gap-4 mb-6">
        <h1 className="flex items-baseline gap-3 text-2xl sm:text-3xl font-semibold tracking-tight text-white">
          Companies
          <span className="text-sm font-normal text-on-surface-variant tabular-nums" aria-live="polite">
            {search ? `${matches.length} of ${companies.length}` : companies.length}
          </span>
        </h1>
        <SearchField label="Find a company" value={query} onChange={onQuery} />
      </div>
      {!matches.length && (
        <p role="status" className="py-6 text-sm text-on-surface-variant">
          {companies.length ? 'No matching companies.' : 'No company problems available.'}
        </p>
      )}
      <ul aria-label="Companies" className="grid gap-3 sm:grid-cols-2 xl:grid-cols-3">
        {matches.map((company) => {
          const { completed, total } = roadmapProgress([company], done);
          return (
            <li key={company.title}>
              <button
                onClick={() => onChoose(company.title)}
                className="group w-full rounded-xl border border-outline-variant/60 bg-surface-container-low p-4 text-left transition-colors hover:border-blue-400/60 hover:bg-surface-container-high focus-visible:outline-blue-400"
              >
                <span className="flex items-center gap-2">
                  <span className="flex-1 font-semibold text-on-surface group-hover:text-secondary">{company.title}</span>
                  <span className={`text-xs tabular-nums ${completed === total ? 'text-teal-300' : 'text-on-surface-variant'}`}>
                    {completed} / {total} done
                  </span>
                  <span aria-hidden="true" className="flex text-outline group-hover:text-secondary">
                    <Icon name="chevron_right" size={18} />
                  </span>
                </span>
                <span aria-hidden="true" className="block mt-3 h-1 rounded-full bg-surface-variant">
                  <span className="block h-full rounded-full bg-teal-400" style={{ width: `${100 * completed / total}%` }} />
                </span>
              </button>
            </li>
          );
        })}
      </ul>
    </>
  );
}

export default function ArgoPracticePage({
  problems, treeLoading, treeError, entries, editorPath, onOpen,
}: ArgoPracticeProps) {
  const [doc, setDoc] = useState<DocumentState>({ kind: 'loading' });
  const [view, setView] = useState<PracticeView>({ kind: 'section', index: 0 });
  const [companyQuery, setCompanyQuery] = useState('');
  const [started, setStarted] = useState(() => new Set<string>());
  const scrollArea = useRef<HTMLDivElement>(null);
  const directoryScroll = useRef(0);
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
  const companies = useMemo(() => groupCompanyProblems(problems), [problems]);
  const done = useMemo(() => new Set(entries.map((entry) => entry.path)), [entries]);
  const inCompanies = view.kind !== 'section';
  const overall = useMemo(
    () => roadmapProgress(inCompanies ? companies : sections, done),
    [inCompanies, companies, sections, done]
  );
  const progress = useMemo(() => sections.map((s) => roadmapProgress([s], done)), [sections, done]);

  useLayoutEffect(() => {
    if (scrollArea.current) scrollArea.current.scrollTop = view.kind === 'directory' ? directoryScroll.current : 0;
  }, [view]);

  if (treeError) {
    return <p role="alert" className="p-lg text-error">Could not load practice. {treeError}</p>;
  }
  if (treeLoading) {
    return <p role="status" className="flex items-center gap-2 m-auto text-sm text-secondary">
      <Icon name="progress_activity" size={18} className="animate-spin" /> Loading practice sections...
    </p>;
  }
  const chapter = view.kind === 'section' ? view.index : null;
  const choose = (next: PracticeView) => {
    if (view.kind === 'directory') directoryScroll.current = scrollArea.current?.scrollTop ?? 0;
    setView(next);
  };

  const open = (target: ProblemTarget) => {
    setStarted((previous) => new Set(previous).add(target.problem.path));
    onOpen(target);
  };

  function content() {
    if (view.kind === 'directory') {
      return (
        <CompanyDirectory
          companies={companies}
          done={done}
          query={companyQuery}
          onQuery={setCompanyQuery}
          onChoose={(name) => choose({ kind: 'company', name })}
        />
      );
    }
    if (view.kind === 'section') {
      if (doc.kind === 'loading') return <p role="status" className="text-secondary">Loading practice sections...</p>;
      if (doc.kind === 'error') return <p role="alert" className="text-error">Could not load practice. {doc.message}</p>;
    }
    const source: ProblemSource = view.kind === 'section'
      ? { kind: 'section', group: sections[view.index], position: `Section ${ordinal(view.index)} of ${sections.length}` }
      : { kind: 'company', group: companies.find((c) => c.title === view.name), onBack: () => choose({ kind: 'directory' }) };
    return (
      <PracticeProblems
        key={view.kind === 'section' ? view.index : `company:${view.name}`}
        source={source}
        overall={overall}
        editorPath={editorPath}
        done={done}
        started={started}
        scrollArea={scrollArea}
        onOpen={open}
      />
    );
  }

  const overallProgress = <OverallProgress {...overall} label={inCompanies ? 'Company progress' : 'Overall progress'} />;
  const companyLink = (
    <button
      aria-current={inCompanies ? 'true' : undefined}
      onClick={() => choose({ kind: 'directory' })}
      className={`flex shrink-0 items-center gap-2.5 rounded-lg px-3 py-3 text-sm font-semibold lg:w-full ${
        inCompanies ? 'bg-blue-400/15 text-secondary' : 'text-on-surface hover:bg-surface-container-high'
      }`}
    >
      <span aria-hidden="true" className="flex"><Icon name="business" size={19} /></span>
      Companies
      <span aria-hidden="true" className="ml-auto hidden lg:inline font-mono text-xs font-normal opacity-80">{companies.length}</span>
    </button>
  );

  return (
    <section
      aria-label="practice"
      className={`min-h-0 min-w-0 safe-left safe-bottom ${
        compact ? 'hidden lg:flex w-[clamp(288px,24vw,370px)] shrink-0 border-r border-outline-variant' : 'flex flex-1'
      }`}
    >
      <aside className={`${compact ? 'hidden' : 'hidden lg:flex'} flex-col w-[clamp(282px,24vw,340px)] bg-surface-container-low border-r border-outline-variant/60`}>
        <div className="px-5 py-6 border-b border-outline-variant/60">
          {overallProgress}
        </div>
        <h2 className="px-5 pb-2 pt-5 text-label-caps text-outline uppercase tracking-widest">Sections · {sections.length}</h2>
        <nav aria-label="Roadmap sections" className="min-h-0 flex-1 overflow-y-auto custom-scrollbar px-2.5 pb-5">
          {sections.map((s, index) => (
            <button
              key={s.title}
              aria-current={chapter === index ? 'true' : undefined}
              onClick={() => choose({ kind: 'section', index })}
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
        <div className="shrink-0 border-t border-outline-variant/60 p-2.5">{companyLink}</div>
      </aside>

      <div ref={scrollArea} className="flex-1 min-w-0 overflow-y-auto custom-scrollbar">
        <div className={compact ? 'p-3' : 'mx-auto max-w-[1080px] px-4 py-5 sm:px-8 sm:py-8 xl:px-12 xl:py-10'}>
          {!compact && (
            <div className="lg:hidden mb-5">
              {overallProgress}
              <div className="mt-4 flex gap-2">
                <select
                  aria-label="Choose section"
                  value={chapter ?? ''}
                  onChange={(e) => choose({ kind: 'section', index: Number(e.target.value) })}
                  className="min-w-0 flex-1 bg-surface-container border border-outline-variant rounded-lg px-2 py-2 text-sm"
                >
                  {inCompanies && <option value="" disabled>Sections</option>}
                  {sections.map((s, i) => (
                    <option value={i} key={s.title}>{ordinal(i)}. {s.title} ({progress[i].completed}/{progress[i].total})</option>
                  ))}
                </select>
                {companyLink}
              </div>
            </div>
          )}

          {content()}
        </div>
      </div>
    </section>
  );
}

type ProblemSource =
  | { kind: 'section'; group: RoadmapSection | undefined; position: string }
  | { kind: 'company'; group: PracticeGroup | undefined; onBack: () => void };

interface PracticeProblemsProps {
  source: ProblemSource;
  overall: ReturnType<typeof roadmapProgress>;
  editorPath: string | null;
  done: ReadonlySet<string>;
  started: ReadonlySet<string>;
  scrollArea: RefObject<HTMLDivElement>;
  onOpen: (target: ProblemTarget) => void;
}

function PracticeProblems({
  source, overall, editorPath, done, started, scrollArea, onOpen,
}: PracticeProblemsProps) {
  const [query, setQuery] = useState('');
  const scrollTop = useRef(0);
  const currentButton = useRef<HTMLButtonElement>(null);
  const returnFocus = useRef<HTMLButtonElement | null>(null);
  const compact = editorPath !== null;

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
  }, [editorPath, scrollArea]);

  const { group } = source;
  if (!group) {
    return <p role="alert" className="text-error">{source.kind === 'company' ? 'Company not found.' : `No practice problems found in ${ROADMAP_DOC}.`}</p>;
  }
  const section = source.kind === 'section' ? source.group : undefined;
  const { completed, total } = roadmapProgress([group], done);
  const search = query.trim().toLowerCase();
  const visible = group.problems.filter((p) => p.title.toLowerCase().includes(search));
  const next = visible.find((p) => p.target && !done.has(p.path));

  const open = ({ target }: RoadmapProblem) => {
    if (!target) return;
    if (!compact) scrollTop.current = scrollArea.current?.scrollTop ?? 0;
    onOpen(target);
  };

  return (
    <>
      <div className={`flex flex-wrap items-center justify-between gap-3 ${compact ? 'mb-3' : 'mb-5'}`}>
        <div className="min-w-0 flex-1">
          <div className="flex items-center justify-between gap-2 text-label-caps uppercase tracking-widest text-blue-300">
            {source.kind === 'company' && !compact ? (
              <button className="flex items-center gap-1 text-sm tracking-normal hover:underline" onClick={source.onBack}>
                <span aria-hidden="true" className="flex"><Icon name="arrow_back" size={16} /></span>
                All companies
              </button>
            ) : (
              <span>{source.kind === 'section' ? source.position : 'Companies'}</span>
            )}
            {compact && <span className="text-on-surface-variant tracking-normal">{overall.completed}/{overall.total} overall</span>}
          </div>
          <h1 className={`mt-1 font-semibold tracking-tight text-white ${compact ? 'text-lg' : 'text-2xl sm:text-3xl'}`}>
            {group.title}
            {section?.translation && !compact && <span lang="zh" className="ml-3 inline-block text-base font-normal tracking-normal text-outline">{section.translation}</span>}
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
      {!compact && section && (section.signals || section.techniques) && <SectionSummary section={section} />}

      <div className={`flex flex-wrap items-center justify-between gap-3 ${compact ? '' : 'mt-7'}`}>
        <h2 className="flex items-center gap-2 font-semibold text-on-surface">
          Problems
          <span className="font-normal text-xs text-on-surface-variant tabular-nums" aria-live="polite">
            {completed} / {total} done
          </span>
        </h2>
        {(!compact || query) && (
          <SearchField label={`Find in ${source.kind}`} value={query} onChange={setQuery} />
        )}
      </div>
      <div className="flex gap-0.5 mt-3 mb-4" role="progressbar" aria-label={`${group.title} progress`} aria-valuenow={completed} aria-valuemax={total}>
        {group.problems.map((p) => (
          <span key={p.path} className={`flex-1 h-1 rounded-sm ${
            done.has(p.path) ? 'bg-teal-400' : started.has(p.path) ? 'bg-blue-400' : 'bg-surface-variant'
          }`} />
        ))}
      </div>
      {visible.length === 0 && <p role="status" className="py-6 text-sm text-on-surface-variant">No matching problems in this {source.kind}.</p>}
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
    </>
  );
}
