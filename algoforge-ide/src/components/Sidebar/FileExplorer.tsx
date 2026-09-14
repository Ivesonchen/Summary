import { createContext, useCallback, useContext, useEffect, useRef, useState } from 'react';
import Icon from '../Icon';
import StudySection from './StudySection';
import type { StudyEntry } from '../../lib/study';
import type { FileNode, FolderNode, ProblemLanguage, ProblemNode, Section, TreeNode } from '../../types';

// Callback to open a specific solution file within a problem. Provided via context
// so it doesn't need threading through every tree-rendering function.
const ProblemFileContext = createContext<((p: ProblemNode, lang: ProblemLanguage) => void) | null>(null);

// Short label per extension for the per-language solution rows.
const EXT_LABEL: Record<string, string> = {
  java: 'Java',
  py: 'Python',
  js: 'JavaScript',
  ts: 'TypeScript',
  cpp: 'C++',
  c: 'C',
  go: 'Go',
  md: 'Write-up',
};

interface FileExplorerProps {
  sections: Section[];
  rootName: string;
  selectedPath: string | null;
  onSelect: (file: FileNode) => void;
  onSelectProblem: (problem: ProblemNode) => void;
  onSelectProblemFile: (problem: ProblemNode, lang: ProblemLanguage) => void;
  onCreate: () => void;
  onSync: () => void;
  onOpenRoadmap: () => void;
  /** True while the roadmap page is showing, so its row reads as selected. */
  roadmapOpen?: boolean;
  onOpenCheatsheet: () => void;
  /** True while the cheat sheet dialog is showing, so its row reads as selected. */
  cheatsheetOpen?: boolean;
  loading: boolean;
  error: string | null;
  open?: boolean;
  onClose?: () => void;
  studyEntries: StudyEntry[];
  onOpenStudy: (path: string) => void;
  onReviewNext: () => void;
  onRemoveStudy: (path: string) => void;
  onOpenStudyDashboard: () => void;
}

// Icon per known top-level section; falls back to a folder icon.
const SECTION_ICON: Record<string, string> = {
  Categories: 'category',
  Companies: 'business',
  Design: 'dashboard',
  Random: 'shuffle',
};

// Accent color per language extension (for the problem's language dots).
const EXT_COLOR: Record<string, string> = {
  java: 'text-error',
  py: 'text-secondary',
  js: 'text-tertiary',
  ts: 'text-primary',
  cpp: 'text-primary',
  c: 'text-outline',
  go: 'text-secondary-fixed-dim',
  md: 'text-tertiary',
};

const DIFFICULTY_COLOR: Record<number, string> = {
  1: 'text-secondary',
  2: 'text-primary',
  3: 'text-tertiary',
  4: 'text-error',
};

/**
 * Callback ref for the active row. Attached only while a row is selected, so
 * React invokes it exactly when that row lands in the DOM — which may be several
 * renders after the selection changed, once the ancestor folders have expanded.
 * Defined at module scope so its identity is stable and it fires once per reveal.
 */
function revealRow(el: HTMLDivElement | null) {
  el?.scrollIntoView({ block: 'center', inline: 'nearest' });
}

function ProblemRow({
  node,
  depth,
  selectedPath,
  onSelectProblem,
}: {
  node: ProblemNode;
  depth: number;
  selectedPath: string | null;
  onSelectProblem: (p: ProblemNode) => void;
}) {
  const onSelectProblemFile = useContext(ProblemFileContext);
  const [open, setOpen] = useState(false);
  // Highlight the problem row when it (or one of its solution files) is active.
  const selfSelected = node.path === selectedPath;
  const childSelected = node.languages.some((l) => l.path === selectedPath);
  const selected = selfSelected || (childSelected && !open);

  // Reveal the solution list when one of its files is opened from elsewhere
  // (roadmap link, study set), so the active file is visible in the tree.
  useEffect(() => {
    if (childSelected) setOpen(true);
  }, [childSelected]);
  // A friendly label for a solution file (e.g. "Java", "Python · v2").
  const fileLabel = (l: ProblemLanguage) => {
    const base = EXT_LABEL[l.ext] ?? l.ext.toUpperCase();
    return l.variant ? `${base} · ${l.variant}` : base;
  };
  return (
    <div>
      <div
        ref={selfSelected ? revealRow : null}
        style={{ paddingLeft: `${depth * 12 + 8}px` }}
        className={`flex items-center gap-xs py-1 pr-sm cursor-pointer rounded font-code-sm text-code-sm ${
          selected
            ? 'bg-surface-variant/40 text-secondary-fixed-dim border-l-2 border-secondary-fixed-dim'
            : 'text-on-surface-variant hover:text-on-surface hover:bg-surface-variant/40'
        }`}
        title={`${node.name} — ${node.languages.map((l) => l.ext).join(', ')}`}
      >
        <button
          onClick={(e) => {
            e.stopPropagation();
            setOpen((o) => !o);
          }}
          className="shrink-0 text-outline hover:text-on-surface"
          aria-label={open ? 'Collapse' : 'Expand solutions'}
        >
          <Icon name={open ? 'expand_more' : 'chevron_right'} size={14} />
        </button>
        <div className="flex items-center gap-xs min-w-0 flex-1" onClick={() => onSelectProblem(node)}>
          <Icon name="code" size={15} className="text-secondary shrink-0" />
          <span className="truncate">{node.name}</span>
          <span className="ml-auto flex items-center gap-[3px] shrink-0">
            {[...new Set(node.languages.map((l) => l.ext))].map((ext) => (
              <span key={ext} className={`text-[8px] font-bold uppercase ${EXT_COLOR[ext] ?? 'text-outline'}`}>
                {ext}
              </span>
            ))}
          </span>
        </div>
      </div>
      {open && (
        <div>
          {node.languages.map((l) => {
            const fileSelected = l.path === selectedPath;
            return (
              <div
                key={l.path}
                ref={fileSelected ? revealRow : null}
                onClick={() => onSelectProblemFile?.(node, l)}
                style={{ paddingLeft: `${depth * 12 + 34}px` }}
                className={`flex items-center gap-xs py-1 pr-sm cursor-pointer rounded font-code-sm text-code-sm ${
                  fileSelected
                    ? 'bg-surface-variant/40 text-secondary-fixed-dim border-l-2 border-secondary-fixed-dim'
                    : 'text-on-surface-variant hover:text-on-surface hover:bg-surface-variant/40'
                }`}
                title={l.path.split('/').pop()}
              >
                <Icon name="description" size={14} className={`shrink-0 ${EXT_COLOR[l.ext] ?? 'text-outline'}`} />
                <span className="truncate">{fileLabel(l)}</span>
                <span className="ml-auto text-[9px] uppercase text-outline shrink-0">{l.ext}</span>
              </div>
            );
          })}
        </div>
      )}
    </div>
  );
}

function FileRow({
  node,
  depth,
  selectedPath,
  onSelect,
}: {
  node: FileNode;
  depth: number;
  selectedPath: string | null;
  onSelect: (f: FileNode) => void;
}) {
  const selected = node.path === selectedPath;
  return (
    <div
      ref={selected ? revealRow : null}
      onClick={() => onSelect(node)}
      style={{ paddingLeft: `${depth * 12 + 8}px` }}
      className={`flex items-center gap-xs py-1 pr-sm cursor-pointer rounded font-code-sm text-code-sm truncate ${
        selected
          ? 'bg-surface-variant/40 text-secondary-fixed-dim border-l-2 border-secondary-fixed-dim'
          : 'text-on-surface-variant hover:text-on-surface hover:bg-surface-variant/40'
      }`}
      title={node.name}
    >
      <Icon name="description" size={15} className="text-outline shrink-0" />
      {node.difficulty != null && (
        <span className={`text-[10px] font-bold shrink-0 ${DIFFICULTY_COLOR[node.difficulty] ?? 'text-outline'}`}>
          [{node.difficulty}]
        </span>
      )}
      <span className="truncate">{node.display}</span>
      <span className="ml-auto text-[9px] uppercase text-outline shrink-0">{node.ext}</span>
    </div>
  );
}


function FolderRow({
  node,
  depth,
  selectedPath,
  onSelect,
  onSelectProblem,
  defaultOpen,
}: {
  node: FolderNode;
  depth: number;
  selectedPath: string | null;
  onSelect: (f: FileNode) => void;
  onSelectProblem: (p: ProblemNode) => void;
  defaultOpen?: boolean;
}) {
  const [open, setOpen] = useState(!!defaultOpen);

  // Expand when the active file lives somewhere beneath this folder.
  const containsSelected = !!selectedPath && selectedPath.startsWith(`${node.path}/`);
  useEffect(() => {
    if (containsSelected) setOpen(true);
  }, [containsSelected]);

  return (
    <div>
      <div
        onClick={() => setOpen((o) => !o)}
        style={{ paddingLeft: `${depth * 12 + 4}px` }}
        className="flex items-center gap-xs py-1 pr-sm text-on-surface hover:bg-surface-variant/40 cursor-pointer rounded font-code-sm text-code-sm"
      >
        <Icon name={open ? 'expand_more' : 'chevron_right'} size={16} className="text-outline shrink-0" />
        <Icon name={open ? 'folder_open' : 'folder'} size={15} className="text-outline shrink-0" />
        <span className="truncate">{node.name}</span>
      </div>
      {open && <div>{renderChildren(node.children, depth + 1, selectedPath, onSelect, onSelectProblem)}</div>}
    </div>
  );
}

/** Render a list of tree children (folders, problems, and loose files). */
function renderChildren(
  children: TreeNode[],
  depth: number,
  selectedPath: string | null,
  onSelect: (f: FileNode) => void,
  onSelectProblem: (p: ProblemNode) => void
) {
  const hasProblems = children.some((c) => c.type === 'problem');
  let lastGroup: number | null | undefined = undefined;

  return children.map((child) => {
    if (child.type === 'folder') {
      return (
        <FolderRow
          key={child.path}
          node={child}
          depth={depth}
          selectedPath={selectedPath}
          onSelect={onSelect}
          onSelectProblem={onSelectProblem}
        />
      );
    }
    if (child.type === 'problem') {
      // Insert a small group divider whenever the group changes within this list.
      const g = child.group ?? null;
      const showDivider = hasProblems && g !== lastGroup;
      lastGroup = g;
      return (
        <div key={child.path}>
          {showDivider && (
            <div
              style={{ paddingLeft: `${depth * 12 + 8}px` }}
              className="flex items-center gap-xs pt-1.5 pb-0.5 text-outline"
            >
              <span className="font-label-caps text-[9px] uppercase tracking-wider">
                {g == null ? 'Ungrouped' : `Group ${g}`}
              </span>
              <span className="flex-1 h-px bg-outline-variant/40" />
            </div>
          )}
          <ProblemRow
            node={child}
            depth={depth}
            selectedPath={selectedPath}
            onSelectProblem={onSelectProblem}
          />
        </div>
      );
    }
    return <FileRow key={child.path} node={child} depth={depth} selectedPath={selectedPath} onSelect={onSelect} />;
  });
}

function SectionGroup({
  section,
  selectedPath,
  onSelect,
  onSelectProblem,
  defaultOpen,
}: {
  section: Section;
  selectedPath: string | null;
  onSelect: (f: FileNode) => void;
  onSelectProblem: (p: ProblemNode) => void;
  defaultOpen?: boolean;
}) {
  const [open, setOpen] = useState(!!defaultOpen);
  const icon = SECTION_ICON[section.name] ?? 'folder';

  // Section children are prefixed with the section name, so this reveals the
  // whole ancestor chain down to the active file.
  const containsSelected = !!selectedPath && selectedPath.startsWith(`${section.name}/`);
  useEffect(() => {
    if (containsSelected) setOpen(true);
  }, [containsSelected]);

  return (
    <div className="pt-2">
      <div
        onClick={() => setOpen((o) => !o)}
        className="flex items-center gap-xs px-sm py-1 cursor-pointer rounded hover:bg-surface-variant/40 text-on-surface"
      >
        <Icon name={open ? 'expand_more' : 'chevron_right'} size={16} className="text-outline shrink-0" />
        <Icon name={icon} size={15} className="text-secondary shrink-0" />
        <span className="font-label-caps text-label-caps uppercase tracking-wider">{section.name}</span>
      </div>
      {open && (
        <div className="space-y-px mt-1">
          {section.children.length === 0 && (
            <div className="pl-8 py-1 text-outline font-code-sm text-code-sm italic">empty</div>
          )}
          {renderChildren(section.children, 1, selectedPath, onSelect, onSelectProblem)}
        </div>
      )}
    </div>
  );
}

export default function FileExplorer({
  sections,
  rootName,
  selectedPath,
  onSelect,
  onSelectProblem,
  onSelectProblemFile,
  onCreate,
  onSync,
  onOpenRoadmap,
  roadmapOpen,
  onOpenCheatsheet,
  cheatsheetOpen,
  loading,
  error,
  open = false,
  onClose,
  studyEntries,
  onOpenStudy,
  onReviewNext,
  onRemoveStudy,
  onOpenStudyDashboard,
}: FileExplorerProps) {
  // On mobile, selecting an item should also dismiss the drawer.
  const selectAndClose = (file: FileNode) => {
    onSelect(file);
    onClose?.();
  };
  const selectProblemAndClose = (problem: ProblemNode) => {
    onSelectProblem(problem);
    onClose?.();
  };
  const selectProblemFileAndClose = (problem: ProblemNode, lang: ProblemLanguage) => {
    onSelectProblemFile(problem, lang);
    onClose?.();
  };

  // Desktop-only adjustable width (persisted). Mobile keeps the fixed drawer width.
  const MIN_WIDTH = 200;
  const MAX_WIDTH = 560;
  const [width, setWidth] = useState<number>(() => {
    const saved = Number(localStorage.getItem('sidebarWidth'));
    return saved >= MIN_WIDTH && saved <= MAX_WIDTH ? saved : 256;
  });
  const resizingRef = useRef(false);

  const onResizeMove = useCallback((e: MouseEvent) => {
    if (!resizingRef.current) return;
    const next = Math.min(MAX_WIDTH, Math.max(MIN_WIDTH, e.clientX));
    setWidth(next);
  }, []);

  const stopResize = useCallback(() => {
    if (!resizingRef.current) return;
    resizingRef.current = false;
    document.body.style.cursor = '';
    document.body.style.userSelect = '';
    setWidth((w) => {
      localStorage.setItem('sidebarWidth', String(w));
      return w;
    });
  }, []);

  useEffect(() => {
    window.addEventListener('mousemove', onResizeMove);
    window.addEventListener('mouseup', stopResize);
    return () => {
      window.removeEventListener('mousemove', onResizeMove);
      window.removeEventListener('mouseup', stopResize);
    };
  }, [onResizeMove, stopResize]);

  const startResize = () => {
    resizingRef.current = true;
    document.body.style.cursor = 'col-resize';
    document.body.style.userSelect = 'none';
  };

  return (
    <>
      {/* Mobile backdrop */}
      <div
        onClick={onClose}
        aria-hidden="true"
        className={`fixed inset-0 bg-black/50 z-40 md:hidden transition-opacity duration-200 ${
          open ? 'opacity-100' : 'opacity-0 pointer-events-none'
        }`}
      />
      <aside
        style={{ ['--sidebar-w' as string]: `${width}px` }}
        className={`fixed inset-y-0 left-0 z-50 w-72 max-w-[85vw] md:z-auto md:w-[var(--sidebar-w)] md:max-w-none flex flex-col h-full overflow-hidden bg-surface-container-low border-r border-outline-variant shrink-0 safe-top safe-left transition-transform duration-200 md:relative ${
          open ? 'translate-x-0' : '-translate-x-full'
        } md:translate-x-0`}
      >
        <div className="p-md border-b border-outline-variant">
          <div className="flex justify-between items-center mb-sm">
            <span className="font-headline-sm text-headline-sm text-on-surface truncate">{rootName || 'ALGORITHMS'}</span>
            <button
              onClick={onClose}
              aria-label="Close file explorer"
              className="md:hidden text-outline hover:text-on-surface"
            >
              <Icon name="close" size={20} />
            </button>
            <Icon name="unfold_more" size={18} className="text-outline hidden md:inline-block" />
          </div>
          <div className="flex items-center gap-xs text-on-surface-variant font-code-sm text-code-sm">
            <Icon name="account_tree" size={14} />
            <span>main branch</span>
          </div>
        </div>

        <div className="flex-1 overflow-y-auto custom-scrollbar p-sm">
          <StudySection
            entries={studyEntries}
            onOpen={onOpenStudy}
            onReviewNext={onReviewNext}
            onRemove={onRemoveStudy}
            onOpenDashboard={() => {
              onOpenStudyDashboard();
              onClose?.();
            }}
            selectedPath={selectedPath}
          />
          {loading && (
            <div className="p-md flex items-center gap-xs text-outline font-code-sm text-code-sm">
              <Icon name="progress_activity" size={16} className="animate-spin text-primary" />
              Loading files…
            </div>
          )}
          {error && <div className="p-md text-error font-code-sm text-code-sm">{error}</div>}

          {/* Roadmap sits alongside the file sections: one note, opened as a page. */}
          <div className="pt-2">
            <div
              onClick={() => {
                onOpenRoadmap();
                onClose?.();
              }}
              title="Browse the practice roadmap and jump straight to a problem"
              className={`flex items-center gap-xs px-sm py-1 cursor-pointer rounded ${
                roadmapOpen
                  ? 'bg-surface-variant/40 text-secondary-fixed-dim'
                  : 'text-on-surface hover:bg-surface-variant/40'
              }`}
            >
              <span className="w-4 shrink-0" />
              <Icon name="map" size={15} className="text-primary shrink-0" />
              <span className="font-label-caps text-label-caps uppercase tracking-wider">Roadmap</span>
            </div>

            {/* Cheat sheets: same idea, but the note is picked inside a dialog. */}
            <div
              onClick={() => {
                onOpenCheatsheet();
                onClose?.();
              }}
              title="Open a cheat sheet from the Cheatsheets folder"
              className={`flex items-center gap-xs px-sm py-1 cursor-pointer rounded ${
                cheatsheetOpen
                  ? 'bg-surface-variant/40 text-secondary-fixed-dim'
                  : 'text-on-surface hover:bg-surface-variant/40'
              }`}
            >
              <span className="w-4 shrink-0" />
              <Icon name="menu_book" size={15} className="text-primary shrink-0" />
              <span className="font-label-caps text-label-caps uppercase tracking-wider">Cheat Sheet</span>
            </div>
          </div>

          {!loading &&
            !error &&
            sections.map((section, i) => (
              <ProblemFileContext.Provider key={section.name} value={selectProblemFileAndClose}>
                <SectionGroup
                  section={section}
                  selectedPath={selectedPath}
                  onSelect={selectAndClose}
                  onSelectProblem={selectProblemAndClose}
                  defaultOpen={i === 0}
                />
              </ProblemFileContext.Provider>
            ))}
        </div>

        <div className="p-sm border-t border-outline-variant space-y-1 safe-bottom">
          <button
            onClick={onCreate}
            className="w-full bg-surface-variant text-on-surface-variant px-md py-2 rounded font-code-sm text-code-sm hover:text-primary transition-colors flex items-center justify-center gap-xs"
          >
            <Icon name="add_circle" size={18} />
            Create
          </button>
          <button
            onClick={onSync}
            title="Commit app-created problems back to the repository"
            className="w-full bg-surface-variant text-on-surface-variant px-md py-2 rounded font-code-sm text-code-sm hover:text-primary transition-colors flex items-center justify-center gap-xs"
          >
            <Icon name="cloud_sync" size={18} />
            Sync to GitHub
          </button>
        </div>

        {/* Desktop resize handle (drag the right edge to adjust width). */}
        <div
          onMouseDown={startResize}
          onDoubleClick={() => {
            setWidth(256);
            localStorage.setItem('sidebarWidth', '256');
          }}
          role="separator"
          aria-orientation="vertical"
          title="Drag to resize · double-click to reset"
          className="hidden md:block absolute top-0 right-0 h-full w-1 cursor-col-resize hover:bg-primary/40 active:bg-primary/60 transition-colors"
        />
      </aside>
    </>
  );
}
