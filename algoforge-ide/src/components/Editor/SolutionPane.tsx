import { useEffect, useState } from 'react';
import Editor from '@monaco-editor/react';
import Icon from '../Icon';
import Markdown from '../Markdown';
import ChatPanel from './ChatPanel';
import type { ChatContext } from './ChatPanel';
import { useEditorShortcuts } from './useEditorShortcuts';

interface SolutionPaneProps {
  content: string;
  monacoLang: string;
  fileName: string | null;
  loading: boolean;
  onChange: (value: string) => void;
  onReset: () => void;
  onSave: (code: string) => void;
  onRun: (code: string) => void;
  runnable: boolean;
  running: boolean;
  canSave: boolean;
  dirty: boolean;
  saving: boolean;
  onMarkDone: (grade: 1 | 2 | 3 | 4) => void;
  canMarkDone: boolean;
  isDone: boolean;
  chatContext: ChatContext;
}

export default function SolutionPane({
  content,
  monacoLang,
  fileName,
  loading,
  onChange,
  onReset,
  onSave,
  onRun,
  runnable,
  running,
  canSave,
  dirty,
  saving,
  onMarkDone,
  canMarkDone,
  isDone,
  chatContext,
}: SolutionPaneProps) {
  const bindShortcuts = useEditorShortcuts(onSave, onRun);
  const [tab, setTab] = useState<'solution' | 'chat'>('solution');
  const [rateOpen, setRateOpen] = useState(false);
  // A `solution.md` write-up opens rendered; the toggle switches to the editor.
  const isMarkdown = monacoLang === 'markdown';
  const [editing, setEditing] = useState(false);
  useEffect(() => {
    setEditing(false);
  }, [fileName]);
  const preview = isMarkdown && !editing;
  return (
    <section className="flex-1 min-w-0 min-h-[60vh] md:min-h-0 bg-surface-container-low flex flex-col overflow-hidden">
      <div className="min-h-9 px-sm flex flex-wrap items-center gap-x-sm bg-surface-container border-b border-outline-variant shrink-0">
        <div className="flex items-center gap-3 h-9">
          <button
            onClick={() => setTab('solution')}
            className={`h-full flex items-center gap-xs font-label-caps text-label-caps uppercase tracking-wider border-b-2 -mb-px transition-colors ${
              tab === 'solution'
                ? 'border-primary text-on-surface'
                : 'border-transparent text-outline hover:text-on-surface-variant'
            }`}
          >
            <Icon name="edit_document" size={14} className="text-primary" />
            Solution
            {dirty && <span className="text-tertiary" title="Unsaved changes">•</span>}
          </button>
          <button
            onClick={() => setTab('chat')}
            className={`h-full flex items-center gap-xs font-label-caps text-label-caps uppercase tracking-wider border-b-2 -mb-px transition-colors ${
              tab === 'chat'
                ? 'border-secondary text-on-surface'
                : 'border-transparent text-outline hover:text-on-surface-variant'
            }`}
          >
            <Icon name="smart_toy" size={14} className="text-secondary" />
            AI Chat
          </button>
        </div>
        {tab === 'solution' && (
          <>
            {fileName && <span title={fileName} className="flex-1 min-w-0 font-code-sm text-code-sm text-outline text-right truncate">{fileName}</span>}
            <div className="ml-auto flex flex-wrap items-center justify-end gap-1.5 min-h-9 py-1">
              {isMarkdown && (
                <button
                  onClick={() => setEditing((e) => !e)}
                  title={preview ? 'Edit the markdown source' : 'Back to the rendered preview'}
                  className={`flex items-center gap-xs px-sm py-0.5 rounded font-body-sm text-body-sm border transition-colors ${
                    preview
                      ? 'border-outline-variant text-on-surface-variant hover:text-primary'
                      : 'border-primary/60 text-primary'
                  }`}
                >
                  <Icon name={preview ? 'edit' : 'visibility'} size={14} />
                  {preview ? 'Edit' : 'Preview'}
                </button>
              )}
              <button
                onClick={() => navigator.clipboard?.writeText(content)}
                title="Copy code"
                className="text-outline hover:text-on-surface"
              >
                <Icon name="content_copy" size={16} />
              </button>
              <button
                onClick={onReset}
                disabled={!dirty || saving}
                title="Revert unsaved changes to the saved file"
                className="text-outline hover:text-on-surface disabled:opacity-40 disabled:cursor-not-allowed"
              >
                <Icon name="restart_alt" size={16} />
              </button>
              <button
                onClick={() => onSave(content)}
                disabled={!canSave || !dirty || saving}
                title={canSave ? 'Save changes to this solution' : 'Open a problem solution to save'}
                className="flex items-center gap-xs px-sm py-0.5 rounded font-body-sm text-body-sm border border-outline-variant text-on-surface-variant hover:text-primary disabled:opacity-40 disabled:cursor-not-allowed"
              >
                <Icon name={saving ? 'progress_activity' : 'save'} size={14} className={saving ? 'animate-spin' : ''} />
                {saving ? 'Saving…' : 'Save'}
              </button>
              <div className="relative">
                <button
                  onClick={() => setRateOpen((o) => !o)}
                  disabled={!canMarkDone}
                  title={
                    canMarkDone
                      ? isDone
                        ? 'Rate this review (updates the FSRS schedule)'
                        : 'Mark done & rate recall (adds to your study set)'
                      : 'Open a problem to mark it done'
                  }
                  className={`flex items-center gap-xs px-sm py-0.5 rounded font-body-sm text-body-sm border transition-colors disabled:opacity-40 disabled:cursor-not-allowed ${
                    isDone
                      ? 'border-secondary/60 text-secondary hover:text-secondary'
                      : 'border-outline-variant text-on-surface-variant hover:text-secondary'
                  }`}
                >
                  <Icon name={isDone ? 'task_alt' : 'check_circle'} size={14} />
                  Done
                  <Icon name="expand_more" size={14} />
                </button>
                {rateOpen && canMarkDone && (
                  <>
                    {/* click-away backdrop */}
                    <div className="fixed inset-0 z-40" onClick={() => setRateOpen(false)} />
                    <div className="absolute right-0 top-full mt-1 z-50 w-40 rounded-lg border border-outline-variant bg-surface-container-high shadow-lg overflow-hidden">
                      <div className="px-2.5 pt-1.5 pb-1 font-label-caps text-[9px] uppercase tracking-wider text-outline">
                        Rate recall
                      </div>
                      {(
                        [
                          { g: 1, label: 'Again', desc: 'Forgot', icon: 'replay', color: 'text-error' },
                          { g: 2, label: 'Hard', desc: 'Struggled', icon: 'trending_down', color: 'text-tertiary-fixed-dim' },
                          { g: 3, label: 'Good', desc: 'Recalled', icon: 'check', color: 'text-secondary' },
                          { g: 4, label: 'Easy', desc: 'Effortless', icon: 'bolt', color: 'text-primary' },
                        ] as const
                      ).map((r) => (
                        <button
                          key={r.g}
                          onClick={() => {
                            onMarkDone(r.g);
                            setRateOpen(false);
                          }}
                          className="w-full flex items-center gap-xs px-2.5 py-1.5 text-left hover:bg-surface-variant/60 transition-colors"
                        >
                          <Icon name={r.icon} size={15} className={`${r.color} shrink-0`} />
                          <span className="font-body-sm text-body-sm text-on-surface">{r.label}</span>
                          <span className="ml-auto font-code-sm text-code-sm text-outline">{r.desc}</span>
                        </button>
                      ))}
                    </div>
                  </>
                )}
              </div>
              <button
                onClick={() => onRun(content)}
                disabled={!runnable || running}
                title={runnable ? 'Run this solution (Ctrl/Cmd+R)' : 'This language cannot be executed by the sandbox'}
                className="flex items-center gap-xs px-sm py-0.5 rounded font-body-sm text-body-sm bg-primary-container text-on-primary-container hover:bg-primary transition-colors disabled:opacity-40 disabled:cursor-not-allowed"
              >
                <Icon name={running ? 'progress_activity' : 'play_arrow'} size={14} className={running ? 'animate-spin' : ''} />
                Run
              </button>
            </div>
          </>
        )}
      </div>
      {/* Both panes stay mounted; we toggle visibility so the AI chat keeps its
          state (and doesn't re-summarize) when switching back and forth. */}
      <div className={`flex-1 min-h-0 ${tab === 'chat' ? 'flex flex-col' : 'hidden'}`}>
        <ChatPanel context={chatContext} />
      </div>
      <div className={`flex-1 min-h-0 relative ${tab === 'solution' ? '' : 'hidden'}`}>
        {loading ? (
          <div className="p-md text-outline font-code-sm text-code-sm">Loading…</div>
        ) : !content && !fileName ? (
          <div className="h-full flex flex-col items-center justify-center text-outline gap-sm">
            <Icon name="code_blocks" size={40} />
            <span className="font-code-sm text-code-sm">Select a file from the explorer</span>
          </div>
        ) : preview ? (
          <div className="h-full overflow-y-auto custom-scrollbar px-lg py-md">
            <Markdown>{content}</Markdown>
          </div>
        ) : (
          <Editor
            height="100%"
            theme="vs-dark"
            language={monacoLang}
            value={content}
            onChange={(v) => onChange(v ?? '')}
            onMount={bindShortcuts}
            options={{
              minimap: { enabled: false },
              fontSize: 13,
              fontFamily: 'JetBrains Mono, monospace',
              lineNumbers: 'on',
              scrollBeyondLastLine: false,
              automaticLayout: true,
              tabSize: 4,
              wordWrap: monacoLang === 'markdown' ? 'on' : 'off',
            }}
          />
        )}
      </div>
    </section>
  );
}
