import { useCallback, useEffect, useMemo, useState } from 'react';
import Icon from './Icon';
import Markdown, { slugify } from './Markdown';
import { fetchDoc } from '../lib/api';

/** The single note rendered by this page: the practice roadmap. */
export const ROADMAP_DOC = 'Cheatsheets/Interview-Problem-Categories.md';

interface RoadmapPageProps {
  /** Open a repo path (solution file or problem folder). False when it isn't in the tree. */
  onOpenProblem: (repoPath: string) => boolean | Promise<boolean>;
  onClose: () => void;
}

/**
 * Resolve a markdown link against the document that contains it, producing a
 * repo-relative POSIX path. Handles `../`, `./` and percent-encoded segments
 * (the roadmap encodes spaces and parentheses).
 */
export function resolveDocLink(docPath: string, href: string): string {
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

/** The `## ` headings of the document, used to build the side outline. */
function outlineOf(markdown: string): { id: string; title: string }[] {
  const out: { id: string; title: string }[] = [];
  let inFence = false;
  for (const line of markdown.split('\n')) {
    if (/^\s*```/.test(line)) inFence = !inFence;
    else if (!inFence) {
      const m = /^##\s+(.+?)\s*$/.exec(line);
      if (m) out.push({ id: slugify(m[1]), title: m[1] });
    }
  }
  return out;
}

/**
 * Full-page practice roadmap. Renders one note - the problem-category map -
 * and turns its problem links into "open this in the editor" actions.
 */
export default function RoadmapPage({ onOpenProblem, onClose }: RoadmapPageProps) {
  const [content, setContent] = useState('');
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState<string | null>(null);
  const [notice, setNotice] = useState<string | null>(null);

  useEffect(() => {
    let cancelled = false;
    setLoading(true);
    setError(null);
    fetchDoc(ROADMAP_DOC)
      .then((doc) => {
        if (!cancelled) setContent(doc.content);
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
  }, []);

  const outline = useMemo(() => outlineOf(content), [content]);

  const handleLink = useCallback(
    async (href: string | undefined) => {
      if (!href) return;
      if (/^(https?:)?\/\//i.test(href) || href.startsWith('mailto:')) {
        window.open(href, '_blank', 'noreferrer');
        return;
      }
      if (href.startsWith('#')) {
        document.getElementById(href.slice(1))?.scrollIntoView({ behavior: 'smooth', block: 'start' });
        return;
      }

      const target = resolveDocLink(ROADMAP_DOC, href);
      setNotice(null);
      const opened = await onOpenProblem(target);
      if (!opened) setNotice(`No problem found for “${target}”.`);
    },
    [onOpenProblem]
  );

  return (
    <div className="flex-1 flex flex-col min-h-0 bg-surface-container-low">
      <div className="h-9 px-md flex items-center gap-sm bg-surface-container border-b border-outline-variant shrink-0">
        <Icon name="map" size={16} className="text-primary" />
        <span className="font-label-caps text-label-caps uppercase tracking-wider text-on-surface">Roadmap</span>
        <span className="font-code-sm text-code-sm text-outline truncate hidden sm:inline">{ROADMAP_DOC}</span>
        <button
          onClick={onClose}
          title="Back to the editor"
          className="ml-auto shrink-0 flex items-center gap-xs px-sm py-0.5 rounded font-body-sm text-body-sm border border-outline-variant text-on-surface-variant hover:text-primary"
        >
          <Icon name="code_blocks" size={14} />
          Editor
        </button>
      </div>

      {notice && (
        <div className="px-md py-1.5 bg-surface-container-high border-b border-outline-variant font-code-sm text-code-sm text-error shrink-0">
          {notice}
        </div>
      )}

      <div className="flex-1 flex min-h-0">
        {/* Section outline, so long documents stay navigable. */}
        {outline.length > 0 && (
          <nav className="hidden lg:block w-64 shrink-0 border-r border-outline-variant overflow-y-auto custom-scrollbar p-sm">
            <div className="px-sm pb-1 font-label-caps text-[9px] uppercase tracking-wider text-outline">
              Sections
            </div>
            {outline.map((h) => (
              <button
                key={h.id}
                onClick={() => document.getElementById(h.id)?.scrollIntoView({ behavior: 'smooth', block: 'start' })}
                className="w-full text-left px-sm py-1 rounded font-code-sm text-code-sm text-on-surface-variant hover:text-on-surface hover:bg-surface-variant/40 truncate"
                title={h.title}
              >
                {h.title}
              </button>
            ))}
          </nav>
        )}

        <div className="flex-1 overflow-y-auto custom-scrollbar px-lg py-md min-h-0">
          {loading && (
            <div className="flex items-center gap-xs text-outline font-code-sm text-code-sm">
              <Icon name="progress_activity" size={16} className="animate-spin text-primary" />
              Loading…
            </div>
          )}
          {error && !loading && (
            <div className="text-error font-code-sm text-code-sm">
              {error}
              <div className="text-outline mt-sm">
                Expected to find <span className="text-on-surface-variant">{ROADMAP_DOC}</span> in the file store. If
                the server runs with FILE_SOURCE=blob, re-run `npm run upload:blob` so the .md files are mirrored.
              </div>
            </div>
          )}
          {!loading && !error && <Markdown onLinkClick={(href) => void handleLink(href)}>{content}</Markdown>}
        </div>
      </div>

      <div className="px-md py-1.5 border-t border-outline-variant font-code-sm text-code-sm text-outline shrink-0">
        Click any problem link to load it into the editor.
      </div>
    </div>
  );
}
