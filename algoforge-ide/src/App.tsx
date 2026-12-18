import { useCallback, useEffect, useMemo, useRef, useState, type MouseEvent as ReactMouseEvent } from 'react';
import HomePage from './components/HomePage';
import TopNavBar from './components/TopNavBar';
import FileExplorer from './components/Sidebar/FileExplorer';
import SolutionPane from './components/Editor/SolutionPane';
import PracticePane from './components/Editor/PracticePane';
import BottomPanel from './components/BottomPanel/Console';
import CreateDialog from './components/CreateDialog';
import GitHubDialog from './components/GitHubDialog';
import CheatsheetDialog from './components/CheatsheetDialog';
import RoadmapPage from './components/RoadmapPage';
import ArgoPracticePage from './components/ArgoPracticePage';
import StudyDashboard from './components/StudyDashboard';
import { extToLanguage, extToMonaco, fetchFile, fetchProblem, fetchTree, runCode, saveSolution, savePlaygroundSolution } from './lib/api';
import { compareRuns } from './lib/compare';
import { routeAtPath, type Route } from './lib/navigation';
import { indexProblems, resolveProblemLink, selectSolution, type ProblemTarget } from './lib/roadmap';
import { pickReviewNext, useStudy } from './lib/study';
import type {
  FileNode,
  Language,
  ProblemLanguage,
  ProblemNode,
  RunResult,
  Section,
  TestOutcome,
} from './types';

// Complete, runnable starter programs (stdin -> stdout model, like an online judge).
const STARTER: Record<Language, string> = {
  java: 'import java.util.*;\n\npublic class Main {\n    public static void main(String[] args) {\n        // Read input from stdin and print your answer.\n        Scanner sc = new Scanner(System.in);\n        System.out.println("Hello from Java");\n    }\n}\n',
  python: 'import sys\n\ndef main():\n    data = sys.stdin.read().split()\n    print("Hello from Python")\n\nmain()\n',
  javascript:
    "const lines = require('fs').readFileSync(0, 'utf8').split('\\n');\nconsole.log('Hello from JavaScript');\n",
  typescript:
    "declare function require(name: string): any;\n\nconst input: string = require('fs').readFileSync(0, 'utf8');\nconsole.log('Hello from TypeScript');\n",
  cpp: '#include <bits/stdc++.h>\nusing namespace std;\n\nint main() {\n    // Read from cin, write to cout.\n    cout << "Hello from C++" << endl;\n    return 0;\n}\n',
  c: '#include <stdio.h>\n\nint main() {\n    printf("Hello from C\\n");\n    return 0;\n}\n',
  go: 'package main\n\nimport "fmt"\n\nfunc main() {\n    fmt.Println("Hello from Go")\n}\n',
  unknown: '// This file type cannot be executed. Study the standard solution on the left.\n',
};

// Languages the sandbox can run and save (extensions the playground can switch between).
const SUPPORTED_EXTS = ['java', 'py', 'js', 'ts', 'cpp', 'c', 'go'];

type Page = Route | 'roadmap' | 'study' | 'practice-editor';

function pageAtLocation(): Route {
  return routeAtPath(window.location.pathname);
}

export default function App() {
  const [sections, setSections] = useState<Section[]>([]);
  const [rootName, setRootName] = useState('');
  const [treeLoading, setTreeLoading] = useState(true);
  const [treeError, setTreeError] = useState<string | null>(null);
  const problems = useMemo(() => indexProblems(sections), [sections]);

  // Selection: either a standalone problem (algorithm folder) or a loose file.
  const [selectedPath, setSelectedPath] = useState<string | null>(null);
  const [title, setTitle] = useState<string | null>(null);
  const [group, setGroup] = useState<number | null>(null);

  const [solution, setSolution] = useState('');
  const [solutionOriginal, setSolutionOriginal] = useState('');
  const [fileLoading, setFileLoading] = useState(false);
  const [fileError, setFileError] = useState<string | null>(null);
  const selection = useRef(0);
  const [solutionName, setSolutionName] = useState<string | null>(null);
  const [activeSolutionPath, setActiveSolutionPath] = useState<string | null>(null);
  const [solutionDirty, setSolutionDirty] = useState(false);
  const [savingSolution, setSavingSolution] = useState(false);
  const [savingVariant, setSavingVariant] = useState(false);
  const [monacoLang, setMonacoLang] = useState('plaintext');
  const [language, setLanguage] = useState<Language>('unknown');

  // Right (playground) pane has its own language, independent of the left solution.
  const [practice, setPractice] = useState(STARTER.unknown);
  const [practiceExt, setPracticeExt] = useState<string | null>(null);
  const [practiceLang, setPracticeLang] = useState<Language>('unknown');
  const [practiceMonaco, setPracticeMonaco] = useState('plaintext');
  const [stdin, setStdin] = useState('');

  const [running, setRunning] = useState(false);
  const [status, setStatus] = useState<string | null>(null);
  const [practiceResult, setPracticeResult] = useState<RunResult | null>(null);
  const [testOutcome, setTestOutcome] = useState<TestOutcome | null>(null);

  const [activeProblem, setActiveProblem] = useState<ProblemNode | null>(null);
  const [createOpen, setCreateOpen] = useState(false);
  const [githubOpen, setGithubOpen] = useState(false);
  const [cheatsheetOpen, setCheatsheetOpen] = useState(false);
  const [page, setPage] = useState<Page>(pageAtLocation);
  const onLanding = page === 'home' || page === 'english' || page === 'design';
  const inPractice = page === 'practice' || page === 'practice-editor';
  const editorVisible = page === 'editor' || page === 'practice-editor';
  const [navOpen, setNavOpen] = useState(false); // mobile sidebar drawer

  const navigate = (event: ReactMouseEvent<HTMLAnchorElement>) => {
    if (event.button || event.metaKey || event.ctrlKey || event.shiftKey || event.altKey) return;
    event.preventDefault();
    const path = event.currentTarget.pathname;
    if (path !== window.location.pathname) window.history.pushState(null, '', path);
    setPage(pageAtLocation());
    setNavOpen(false);
  };

  useEffect(() => {
    const onPopState = () => {
      setPage(pageAtLocation());
      setNavOpen(false);
    };
    window.addEventListener('popstate', onPopState);
    return () => window.removeEventListener('popstate', onPopState);
  }, []);

  useEffect(() => {
    document.title = inPractice ? 'Argo practice | playground' : 'playground';
    document.querySelector('meta[name="theme-color"]')?.setAttribute('content', onLanding ? '#000000' : '#131315');
  }, [inPractice, onLanding]);

  // Adjustable split between the two editor panes (left width %, desktop only).
  const editorRowRef = useRef<HTMLDivElement>(null);
  const splitResizingRef = useRef(false);
  const [leftPct, setLeftPct] = useState<number>(() => {
    const saved = Number(localStorage.getItem('editorSplit'));
    return saved >= 20 && saved <= 80 ? saved : 50;
  });

  const onSplitMove = useCallback((e: MouseEvent) => {
    if (!splitResizingRef.current || !editorRowRef.current) return;
    const rect = editorRowRef.current.getBoundingClientRect();
    const pct = ((e.clientX - rect.left) / rect.width) * 100;
    setLeftPct(Math.min(80, Math.max(20, pct)));
  }, []);

  const stopSplit = useCallback(() => {
    if (!splitResizingRef.current) return;
    splitResizingRef.current = false;
    document.body.style.cursor = '';
    document.body.style.userSelect = '';
    setLeftPct((p) => {
      localStorage.setItem('editorSplit', String(Math.round(p)));
      return p;
    });
  }, []);

  useEffect(() => {
    window.addEventListener('mousemove', onSplitMove);
    window.addEventListener('mouseup', stopSplit);
    return () => {
      window.removeEventListener('mousemove', onSplitMove);
      window.removeEventListener('mouseup', stopSplit);
    };
  }, [onSplitMove, stopSplit]);

  const startSplit = () => {
    splitResizingRef.current = true;
    document.body.style.cursor = 'col-resize';
    document.body.style.userSelect = 'none';
  };

  // Study / spaced-repetition set (localStorage-backed).
  const study = useStudy(!onLanding);

  const refreshTree = useCallback(async (): Promise<Section[]> => {
    const t = await fetchTree();
    setSections(t.sections);
    setRootName(t.root.toUpperCase());
    return t.sections;
  }, []);

  useEffect(() => {
    if (onLanding || !treeLoading) return;
    refreshTree()
      .catch((e) => setTreeError(e.message))
      .finally(() => setTreeLoading(false));
  }, [refreshTree, onLanding, treeLoading]);

  // Load one solution file into the LEFT (solution) pane and reset run state.
  // A `solution.md` write-up is shown whole (statement, notes and code); the
  // returned `codeExt` is the language of its embedded code block, which the
  // caller uses to pick the playground language. Returns the ext to practise in.
  const loadSolution = useCallback(async (filePath: string, ext: string): Promise<string | null> => {
    const request = ++selection.current;
    setFileLoading(true);
    setFileError(null);
    setSolution('');
    setRunning(false);
    setPracticeResult(null);
    setTestOutcome(null);
    setStatus(null);
    setLanguage(extToLanguage(ext));
    setMonacoLang(extToMonaco(ext));
    setSolutionName(filePath.split('/').pop() ?? null);
    setActiveSolutionPath(filePath);
    setSolutionDirty(false);
    try {
      const res = await fetchFile(filePath);
      if (request !== selection.current) return null;
      setSolution(res.content);
      setSolutionOriginal(res.content);
      if (res.ext && res.ext !== ext) {
        setLanguage(extToLanguage(res.ext));
        setMonacoLang(extToMonaco(res.ext));
      }
      return res.codeExt ?? res.ext ?? ext;
    } catch (e) {
      if (request === selection.current) {
        setFileError(e instanceof Error ? e.message : 'Failed to load the solution.');
      }
      return null;
    } finally {
      if (request === selection.current) setFileLoading(false);
    }
  }, []);

  // Set the RIGHT (playground) pane language and load a fresh starter for it.
  const applyPracticeLanguage = useCallback((ext: string) => {
    const lang = extToLanguage(ext);
    setPracticeExt(ext);
    setPracticeLang(lang);
    setPracticeMonaco(extToMonaco(ext));
    setPractice(STARTER[lang]);
  }, []);

  const handleSelectProblem = useCallback(
    async (problem: ProblemNode, lang?: ProblemLanguage) => {
      setSelectedPath(lang?.path ?? problem.path);
      setTitle(problem.name);
      setActiveProblem(problem);
      setGroup(problem.group ?? null);
      const preferred = selectSolution({ problem, language: lang });
      const ext = await loadSolution(preferred.path, preferred.ext);
      if (!ext) return;
      applyPracticeLanguage(ext);
      const request = selection.current;
      fetchProblem(problem.path)
        .then((p) => {
          if (request === selection.current) setGroup(p.meta?.group ?? null);
        })
        .catch(() => {
          if (request === selection.current) setStatus('Could not refresh the problem group.');
        });
    },
    [loadSolution, applyPracticeLanguage]
  );

  // Open a study-set problem by its path (resolve the node from the tree).
  // Opening a problem always returns to the editor, so picking one from the
  // review schedule drops straight into practising it.
  const handleOpenStudy = useCallback(
    (path: string) => {
      const found = problems.get(path);
      if (found) {
        setPage('editor');
        handleSelectProblem(found);
      } else {
        setStatus('That problem is no longer in the tree.');
      }
    },
    [problems, handleSelectProblem]
  );

  const handleOpenFromDoc = useCallback(
    (repoPath: string) => {
      const target = resolveProblemLink(problems, repoPath);
      if (!target) return false;
      void handleSelectProblem(target.problem, target.language);
      setPage('editor');
      setCheatsheetOpen(false);
      setNavOpen(false);
      return true;
    },
    [problems, handleSelectProblem]
  );

  const openPractice = ({ problem, language: variant }: ProblemTarget) => {
    if (fileError || activeProblem?.path !== problem.path || (variant && variant.path !== activeSolutionPath)) {
      void handleSelectProblem(problem, variant);
    }
    setPage('practice-editor');
  };

  // Pick the most-due problem from the study set and open it.
  const handleReviewNext = useCallback(() => {
    const next = pickReviewNext(study.entries);
    if (!next) {
      setStatus('No problems marked as done yet.');
      return;
    }
    handleOpenStudy(next.path);
  }, [study.entries, handleOpenStudy]);

  // Mark the currently-open problem as done with an FSRS grade (Again/Hard/Good/Easy).
  const handleMarkDone = useCallback(
    (grade: 1 | 2 | 3 | 4 = 3) => {
      if (!activeProblem) return;
      const alreadyDone = study.isDone(activeProblem.path);
      study.markDone(
        {
          path: activeProblem.path,
          title: activeProblem.name,
          group: activeProblem.group ?? null,
          ext: activeProblem.languages[0]?.ext ?? null,
        },
        grade
      );
      const label = { 1: 'Again', 2: 'Hard', 3: 'Good', 4: 'Easy' }[grade];
      setStatus(
        alreadyDone
          ? `Reviewed “${activeProblem.name}” (${label})`
          : `Marked “${activeProblem.name}” as done (${label})`
      );
    },
    [activeProblem, study]
  );

  // Revert unsaved edits in the LEFT (solution) pane back to the loaded file.
  const handleResetSolution = useCallback(() => {
    setSolution(solutionOriginal);
    setSolutionDirty(false);
  }, [solutionOriginal]);

  // Save edits to the currently-open solution file (left pane), overwriting it.
  const handleSaveSolution = useCallback(async (code: string) => {
    if (!activeSolutionPath || !activeProblem || savingSolution) return;
    const request = selection.current;
    setSavingSolution(true);
    setStatus('Saving solution…');
    try {
      await saveSolution({ path: activeSolutionPath, content: code });
      if (request !== selection.current) return;
      setSolutionDirty(false);
      setSolutionOriginal(code);
      setStatus(`Saved ${activeSolutionPath.split('/').pop()}`);
    } catch (e) {
      if (request === selection.current) setStatus(`Save failed: ${(e as Error).message}`);
    } finally {
      setSavingSolution(false);
    }
  }, [activeSolutionPath, activeProblem, savingSolution]);

  // Switch the RIGHT (playground) pane language (resets to that language's starter).
  const handleSwitchPracticeLanguage = useCallback(
    (ext: string) => {
      applyPracticeLanguage(ext);
    },
    [applyPracticeLanguage]
  );

  // Save the playground code as a language-typed solution under the problem.
  // Auto-names the file server-side (solution.<ext> or next solution.v<N>.<ext>),
  // then refreshes the tree and opens the saved file in the left pane.
  const handleSavePractice = useCallback(async (code: string) => {
    if (!activeProblem || !practiceExt || savingVariant) return;
    const request = selection.current;
    setSavingVariant(true);
    setStatus('Saving solution…');
    try {
      const { solutionPath } = await savePlaygroundSolution({
        problemPath: activeProblem.path,
        ext: practiceExt,
        content: code,
      });
      const next = await refreshTree();
      if (request !== selection.current) return;
      const found = indexProblems(next).get(activeProblem.path);
      if (found) {
        setActiveProblem(found);
      }
      if (await loadSolution(solutionPath, practiceExt)) setStatus(`Saved ${solutionPath.split('/').pop()}`);
    } catch (e) {
      if (request === selection.current) setStatus(`Save failed: ${(e as Error).message}`);
    } finally {
      setSavingVariant(false);
    }
  }, [activeProblem, practiceExt, savingVariant, refreshTree, loadSolution]);

  // Selecting a loose (non-problem) file.
  const handleSelect = useCallback(
    async (file: FileNode) => {
      setSelectedPath(file.path);
      setTitle(file.display);
      setActiveProblem(null);
      setGroup(null);
      const ext = await loadSolution(file.path, file.ext);
      if (ext) applyPracticeLanguage(ext);
    },
    [loadSolution, applyPracticeLanguage]
  );

  // After creating a problem or solution: refresh the tree and select the result.
  const handleCreated = useCallback(
    async (createdPath: string, kind: 'problem' | 'solution') => {
      const problemPath = kind === 'problem' ? createdPath : createdPath;
      const next = await refreshTree();
      const found = indexProblems(next).get(problemPath);
      if (found) await handleSelectProblem(found);
    },
    [refreshTree, handleSelectProblem]
  );

  // Run the code from either pane: 'practice' (right playground) or 'solution' (left).
  const handleRun = useCallback(
    async (source: 'practice' | 'solution', code: string) => {
      if (running || fileLoading || fileError) return;
      const request = selection.current;

      const lang = source === 'solution' ? language : practiceLang;
      if (lang === 'unknown') {
        setStatus('This language cannot be executed by the sandbox.');
        return;
      }

      setRunning(true);
      setStatus('Submitting to sandbox…');

      const res = await runCode(code, lang, stdin);
      if (request !== selection.current) return;
      setPracticeResult(res);

      // Auto-compare only when running the playground against a same-language solution.
      if (source === 'practice' && language !== 'unknown' && language === practiceLang) {
        setStatus('Comparing against standard solution…');
        const refRes = await runCode(solution, language, stdin);
        if (request !== selection.current) return;
        setTestOutcome(compareRuns(res, refRes));
      } else {
        setTestOutcome(null);
      }

      setStatus(res.ok ? `${res.statusText} · ${res.timeMs ?? '?'}ms` : res.statusText || 'Error');
      setRunning(false);
    },
    [running, fileLoading, fileError, practiceLang, language, stdin, solution]
  );

  useEffect(() => {
    if (!editorVisible) return;
    const onKey = (e: KeyboardEvent) => {
      if (e.key === 'Escape' && page === 'practice-editor' && (!e.defaultPrevented || e.target === document.body)) {
        setPage('practice');
      }
      if (!e.defaultPrevented && (e.metaKey || e.ctrlKey) && e.key.toLowerCase() === 'r') {
        e.preventDefault();
        void handleRun('practice', practice);
      }
    };
    window.addEventListener('keydown', onKey);
    return () => window.removeEventListener('keydown', onKey);
  }, [editorVisible, page, handleRun, practice]);

  if (onLanding) return <HomePage page={page} onNavigate={navigate} />;

  return (
    <div className="h-[100dvh] flex flex-col overflow-hidden">
      <TopNavBar
        fileName={title}
        group={group}
        onToggleNav={() => setNavOpen((v) => !v)}
        inPractice={inPractice}
        onNavigate={navigate}
        onCloseEditor={page === 'practice-editor' ? () => setPage('practice') : undefined}
      />
      <main className="flex-1 flex overflow-hidden min-h-0 relative">
        {inPractice ? (
          <ArgoPracticePage
            problems={problems}
            treeLoading={treeLoading}
            treeError={treeError}
            entries={study.entries}
            editorPath={page === 'practice-editor' ? activeProblem?.path ?? null : null}
            onOpen={openPractice}
          />
        ) : <FileExplorer
          sections={sections}
          rootName={rootName}
          selectedPath={selectedPath}
          onSelect={(file) => { setPage('editor'); void handleSelect(file); }}
          onSelectProblem={(problem) => { setPage('editor'); void handleSelectProblem(problem); }}
          onSelectProblemFile={(problem, lang) => { setPage('editor'); void handleSelectProblem(problem, lang); }}
          onCreate={() => setCreateOpen(true)}
          onSync={() => setGithubOpen(true)}
          onOpenRoadmap={() => setPage('roadmap')}
          roadmapOpen={page === 'roadmap'}
          onOpenCheatsheet={() => setCheatsheetOpen(true)}
          cheatsheetOpen={cheatsheetOpen}
          loading={treeLoading}
          error={treeError}
          open={navOpen}
          onClose={() => setNavOpen(false)}
          studyEntries={study.entries}
          onOpenStudy={handleOpenStudy}
          onReviewNext={handleReviewNext}
          onRemoveStudy={study.remove}
          onOpenStudyDashboard={() => setPage('study')}
        />}
        <div className={`flex-1 flex-col min-w-0 ${page === 'practice' ? 'hidden' : 'flex'}`}>
          {page === 'roadmap' ? (
            <RoadmapPage onOpenProblem={handleOpenFromDoc} onClose={() => setPage('editor')} />
          ) : page === 'study' ? (
            <StudyDashboard
              entries={study.entries}
              onOpen={handleOpenStudy}
              onRemove={study.remove}
              onReviewNext={handleReviewNext}
              onClose={() => setPage('editor')}
            />
          ) : fileError ? (
            <p role="alert" className="p-lg text-error">{fileError} Select the problem again to retry.</p>
          ) : inPractice && fileLoading ? (
            <p role="status" className="p-lg text-secondary">Loading {title}...</p>
          ) : page === 'practice' && !activeProblem ? null : (
            <>
              <div
                ref={editorRowRef}
                className="flex-1 flex flex-col md:flex-row overflow-y-auto md:overflow-hidden gap-panel-gap bg-outline-variant/30 min-h-0"
              >
                <div
                  className="flex w-full md:w-[var(--editor-split)] md:min-w-0 min-h-[60vh] md:min-h-0"
                  style={{ ['--editor-split' as string]: `${leftPct}%` }}
                >
                  <SolutionPane
                    key={activeProblem?.path ?? selectedPath}
                    content={solution}
                    monacoLang={monacoLang}
                    fileName={solutionName}
                    loading={fileLoading}
                    onChange={(v) => {
                      setSolution(v);
                      setSolutionDirty(true);
                    }}
                    onReset={handleResetSolution}
                    onSave={handleSaveSolution}
                    onRun={(code) => handleRun('solution', code)}
                    runnable={language !== 'unknown'}
                    running={running}
                    canSave={activeProblem != null}
                    dirty={solutionDirty}
                    saving={savingSolution}
                    onMarkDone={handleMarkDone}
                    canMarkDone={activeProblem != null}
                    isDone={activeProblem != null && study.isDone(activeProblem.path)}
                    chatContext={{
                      problemPath: activeProblem?.path ?? null,
                      title,
                      language: practiceLang === 'unknown' ? language : practiceLang,
                      solution,
                      practice,
                    }}
                  />
                </div>
                {/* Draggable divider between the two editor panes (desktop only). */}
                <div
                  onMouseDown={startSplit}
                  onDoubleClick={() => {
                    setLeftPct(50);
                    localStorage.setItem('editorSplit', '50');
                  }}
                  role="separator"
                  aria-orientation="vertical"
                  title="Drag to resize · double-click to reset"
                  className="hidden md:block w-1 shrink-0 cursor-col-resize hover:bg-primary/40 active:bg-primary/60 transition-colors"
                />
                <PracticePane
                  value={practice}
                  monacoLang={practiceMonaco}
                  languages={SUPPORTED_EXTS}
                  activeExt={practiceExt}
                  onSwitchLanguage={handleSwitchPracticeLanguage}
                  onChange={setPractice}
                  onReset={() => setPractice(STARTER[practiceLang])}
                  onRun={(code) => handleRun('practice', code)}
                  onSave={handleSavePractice}
                  runnable={practiceLang !== 'unknown'}
                  running={running}
                  canSave={activeProblem != null && practiceLang !== 'unknown'}
                  saving={savingVariant}
                />
              </div>
              <BottomPanel
                stdin={stdin}
                onStdinChange={setStdin}
                practiceResult={practiceResult}
                testOutcome={testOutcome}
                status={status}
                running={running}
              />
            </>
          )}
        </div>
      </main>
      {createOpen && (
        <CreateDialog
          sections={sections}
          activeProblem={activeProblem}
          onClose={() => setCreateOpen(false)}
          onCreated={handleCreated}
        />
      )}
      {githubOpen && <GitHubDialog onClose={() => setGithubOpen(false)} />}
      {cheatsheetOpen && (
        <CheatsheetDialog onClose={() => setCheatsheetOpen(false)} onOpenProblem={handleOpenFromDoc} />
      )}
    </div>
  );
}
