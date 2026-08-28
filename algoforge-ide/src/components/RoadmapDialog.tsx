import { useCallback, useEffect, useMemo, useState } from 'react';
import ReactMarkdown from 'react-markdown';
import remarkGfm from 'remark-gfm';
import Icon from './Icon';
import { fetchDoc, fetchDocs } from '../lib/api';
import type { DocSummary } from '../types';

interface RoadmapDialogProps {
  onClose: () => void;
  /** Open a repo path (solution file or problem folder). Returns false when it isn't in the tree. */
  onOpenProblem: (repoPath: string) => boolean | Promise<boolean>;
}

const LAST_DOC_KEY = 'roadmapDoc';
const PREFERRED_DOC = 'Interview-Problem-Categories.md';

/**
 * Resolve a markdown link against the document that contains it, producing a
 * repo-relative POSIX path. Handles `../`, `./` and percent-encoded segments
 * (the roadmap encodes spaces and parentheses).
 */
function resolveDocLink(docPath: string, href: string): string {
  const withoutFragment = href.split('#')[0].split('?')[0];
  const segments = docPath.split('/').slice(0, -1);
  for (const raw of withoutFragment.split('/')) {
    if (!raw || raw === '.') continue;
    if (raw === '..') {
      segments.pop();
      continue;
    }
    let decoded = raw;
    try {
      decoded = decodeURIComponent(raw);
    } catch {
      // Leave the segment as-is when it isn't valid percent-encoding.
    }
    segments.push(decoded);
  }
  return segments.join('/');
}

/**
 * Read-only viewer for the repo's markdown notes, used as the practice roadmap.
 * Links that point at a solution file (or a problem folder) load that problem
 * into the editor; links to other notes navigate within the viewer.
 */
export default function RoadmapDialog({ onClose, onOpenProblem }: RoadmapDialogProps) {
  const [docs, setDocs] = useState<DocSummary[]>([]);
  const [docPath, setDocPath] = useState<string | null>(null);
  const [content, setContent] = useState('');
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState<string | null>(null);
  const [notice, setNotice] = useState<string | null>(null);

  useEffect(() => {
    fetchDocs()
      .then((list) => {
        setDocs(list);
        const remembered = localStorage.getItem(LAST_DOC_KEY);
        const pick =
          list.find((d) => d.path === remembered) ??
          list.find((d) => d.path.endsWith(PREFERRED_DOC)) ??
          list[0];
        if (pick) setDocPath(pick.path);
        else {
          setLoading(false);
          setError(
            'No markdown notes found in the file store. If the server runs with FILE_SOURCE=blob, re-run `npm run upload:blob` so the .md files are mirrored to the container.'
          );
        }
      })
      .catch((e) => {
        setError((e as Error).message);
        setLoading(false);
      });
  }, []);

  useEffect(() => {
    if (!docPath) return;
    let cancelled = false;
    setLoading(true);
    setError(null);
    setNotice(null);
    fetchDoc(docPath)
      .then((doc) => {
        if (cancelled) return;
        setContent(doc.content);
        localStorage.setItem(LAST_DOC_KEY, doc.path);
      })
      .catch((e) => {
        if (!cancelled) setError((e as Error).message);
      })
      .finally(() => {
        if (!cancelled) setLoading(false);
      });
    return () => {
      cancelled = true;
    };
  }, [docPath]);

  useEffect(() => {
    const onKey = (e: KeyboardEvent) => {
      if (e.key === 'Escape') onClose();
    };
    window.addEventListener('keydown', onKey);
    return () => window.removeEventListener('keydown', onKey);
  }, [onClose]);

  const handleLink = useCallback(
    async (href: string | undefined) => {
      if (!href || !docPath) return;
      if (/^(https?:)?\/\//i.test(href) || href.startsWith('mailto:')) {
        window.open(href, '_blank', 'noreferrer');
        return;
      }
      if (href.startsWith('#')) return; // in-page anchor: nothing to resolve

      const target = resolveDocLink(docPath, href);
      if (target.toLowerCase().endsWith('.md')) {
        setDocPath(target);
        return;
      }

      const opened = await onOpenProblem(target);
      if (opened) onClose();
      else setNotice(`No problem found for “${target}”.`);
    },
    [docPath, onOpenProblem, onClose]
  );

  const components = useMemo(
    () => ({
      h1: ({ children }: { children?: React.ReactNode }) => (
        <h1 className="font-headline-md text-headline-md font-semibold text-primary mt-lg mb-sm first:mt-0">
          {children}
        </h1>
      ),
      h2: ({ children }: { children?: React.ReactNode }) => (
        <h2 className="font-headline-sm text-headline-sm font-semibold text-on-surface mt-lg mb-sm pb-1 border-b border-outline-variant/60">
          {children}
        </h2>
      ),
      h3: ({ children }: { children?: React.ReactNode }) => (
        <h3 className="font-body-sm text-body-sm font-bold text-tertiary mt-md mb-xs uppercase tracking-wide">
          {children}
        </h3>
      ),
      p: ({ children }: { children?: React.ReactNode }) => (
        <p className="text-body-sm text-on-surface-variant leading-relaxed my-sm">{children}</p>
      ),
      ul: ({ children }: { children?: React.ReactNode }) => (
        <ul className="list-disc pl-6 space-y-1 my-sm text-body-sm text-on-surface-variant">{children}</ul>
      ),
      ol: ({ children }: { children?: React.ReactNode }) => (
        <ol className="list-decimal pl-6 space-y-1 my-sm text-body-sm text-on-surface-variant">{children}</ol>
      ),
      li: ({ children }: { children?: React.ReactNode }) => (
        <li className="marker:text-outline leading-relaxed">{children}</li>
      ),
      blockquote: ({ children }: { children?: React.ReactNode }) => (
        <blockquote className="border-l-2 border-primary/50 bg-surface-container-high/40 pl-md py-xs my-sm text-on-surface-variant">
          {children}
        </blockquote>
      ),
      hr: () => <hr className="my-lg border-outline-variant/50" />,
      strong: ({ children }: { children?: React.ReactNode }) => (
        <strong className="font-bold text-on-surface">{children}</strong>
      ),
      table: ({ children }: { children?: React.ReactNode }) => (
        <div className="overflow-x-auto custom-scrollbar my-md">
          <table className="border-collapse w-full text-code-sm font-code-sm">{children}</table>
        </div>
      ),
      th: ({ children }: { children?: React.ReactNode }) => (
        <th className="border border-outline-variant/60 bg-surface-container-high px-2 py-1 text-left font-bold text-on-surface">
          {children}
        </th>
      ),
      td: ({ children }: { children?: React.ReactNode }) => (
        <td className="border border-outline-variant/60 px-2 py-1 align-top text-on-surface-variant">{children}</td>
      ),
      code: ({ children }: { children?: React.ReactNode }) => (
        <code className="px-1 py-0.5 rounded bg-surface-container-high border border-outline-variant/40 font-code-sm text-code-sm text-tertiary-fixed">
          {children}
        </code>
      ),
      a: ({ children, href }: { children?: React.ReactNode; href?: string }) => (
        <a
          href={href}
          onClick={(e) => {
            e.preventDefault();
            void handleLink(href);
          }}
          title={href}
          className="text-primary underline decoration-primary/40 underline-offset-2 hover:decoration-primary hover:bg-primary/10 rounded px-0.5 cursor-pointer"
        >
          {children}
        </a>
      ),
    }),
    [handleLink]
  );

  return (
    <div className="fixed inset-0 z-[100] flex items-center justify-center bg-black/50 p-2" onClick={onClose}>
      <div
        className="w-full max-w-[1000px] h-[90dvh] flex flex-col bg-surface-container border border-outline-variant rounded-xl shadow-xl overflow-hidden"
        onClick={(e) => e.stopPropagation()}
      >
        <div className="flex items-center gap-sm px-md py-sm border-b border-outline-variant shrink-0">
          <Icon name="map" size={20} className="text-primary" />
          <span className="font-headline-sm text-headline-sm text-on-surface shrink-0">Roadmap</span>
          <select
            value={docPath ?? ''}
            onChange={(e) => setDocPath(e.target.value)}
            className="ml-auto min-w-0 max-w-[46%] bg-surface-container-high border border-outline-variant rounded px-2 py-1 font-code-sm text-code-sm text-on-surface-variant"
          >
            {docs.map((doc) => (
              <option key={doc.path} value={doc.path}>
                {doc.folder ? `${doc.folder}/${doc.name}` : doc.name}
              </option>
            ))}
          </select>
          <button
            onClick={onClose}
            aria-label="Close roadmap"
            className="text-outline hover:text-on-surface shrink-0"
          >
            <Icon name="close" size={20} />
          </button>
        </div>

        {notice && (
          <div className="px-md py-1.5 bg-surface-container-high border-b border-outline-variant font-code-sm text-code-sm text-error shrink-0">
            {notice}
          </div>
        )}

        <div className="flex-1 overflow-y-auto custom-scrollbar px-lg py-md min-h-0">
          {loading && (
            <div className="flex items-center gap-xs text-outline font-code-sm text-code-sm">
              <Icon name="progress_activity" size={16} className="animate-spin text-primary" />
              Loading…
            </div>
          )}
          {error && !loading && <div className="text-error font-code-sm text-code-sm">{error}</div>}
          {!loading && !error && (
            <ReactMarkdown remarkPlugins={[remarkGfm]} components={components}>
              {content}
            </ReactMarkdown>
          )}
        </div>

        <div className="px-md py-1.5 border-t border-outline-variant font-code-sm text-code-sm text-outline shrink-0">
          Click any problem link to load it into the editor.
        </div>
      </div>
    </div>
  );
}
