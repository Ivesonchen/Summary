import { useCallback, useEffect, useMemo, useState } from 'react';
import Icon from './Icon';
import Markdown from './Markdown';
import { fetchDoc, fetchDocs } from '../lib/api';
import { ROADMAP_DOC, resolveDocLink } from '../lib/roadmap';
import type { DocSummary } from '../types';

/** Folder whose markdown notes are offered in the picker. */
export const CHEATSHEET_FOLDER = 'Cheatsheets';

const LAST_DOC_KEY = 'cheatsheetDoc';

interface CheatsheetDialogProps {
  onClose: () => void;
  /** Open a repo path (solution file or problem folder). Returns false when it isn't in the tree. */
  onOpenProblem: (repoPath: string) => boolean | Promise<boolean>;
}

/**
 * Read-only viewer for the cheat sheets in `Cheatsheets/`. A picker in the
 * header switches between the notes; links that point at a solution file (or a
 * problem folder) load that problem into the editor, links to other notes
 * navigate within the viewer.
 */
export default function CheatsheetDialog({ onClose, onOpenProblem }: CheatsheetDialogProps) {
  const [docs, setDocs] = useState<DocSummary[]>([]);
  const [docPath, setDocPath] = useState<string | null>(null);
  const [content, setContent] = useState('');
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState<string | null>(null);
  const [notice, setNotice] = useState<string | null>(null);

  useEffect(() => {
    let cancelled = false;
    fetchDocs()
      .then((list) => {
        if (cancelled) return;
        // The roadmap lives in the same folder but has its own page.
        const sheets = list.filter((d) => d.folder === CHEATSHEET_FOLDER && d.path !== ROADMAP_DOC);
        setDocs(sheets);
        const remembered = localStorage.getItem(LAST_DOC_KEY);
        const pick = sheets.find((d) => d.path === remembered) ?? sheets[0];
        if (pick) setDocPath(pick.path);
        else {
          setLoading(false);
          setError(
            `No markdown notes found under ${CHEATSHEET_FOLDER}/. If the server runs with FILE_SOURCE=blob, re-run \`npm run upload:blob\` so the .md files are mirrored to the container.`
          );
        }
      })
      .catch((e) => {
        if (cancelled) return;
        setError((e as Error).message);
        setLoading(false);
      });
    return () => {
      cancelled = true;
    };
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

  // The picker lists notes in the cheat sheet folder; a note reached by
  // following a link can sit elsewhere, so keep it selectable too.
  const options = useMemo(() => {
    if (docPath && !docs.some((d) => d.path === docPath)) {
      return [...docs, { path: docPath, name: docPath.split('/').pop() ?? docPath, folder: '' }];
    }
    return docs;
  }, [docs, docPath]);

  const handleLink = useCallback(
    async (href: string | undefined) => {
      if (!href || !docPath) return;
      if (/^(https?:)?\/\//i.test(href) || href.startsWith('mailto:')) {
        window.open(href, '_blank', 'noreferrer');
        return;
      }
      if (href.startsWith('#')) {
        document.getElementById(href.slice(1))?.scrollIntoView({ behavior: 'smooth', block: 'start' });
        return;
      }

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

  return (
    <div className="fixed inset-0 z-[100] flex items-center justify-center bg-black/50 p-2" onClick={onClose}>
      <div
        className="w-full max-w-[1000px] h-[90dvh] flex flex-col bg-surface-container border border-outline-variant rounded-xl shadow-xl overflow-hidden"
        onClick={(e) => e.stopPropagation()}
      >
        <div className="flex items-center gap-sm px-md py-sm border-b border-outline-variant shrink-0">
          <Icon name="menu_book" size={20} className="text-primary" />
          <span className="font-headline-sm text-headline-sm text-on-surface shrink-0">Cheat Sheet</span>
          <select
            value={docPath ?? ''}
            onChange={(e) => setDocPath(e.target.value)}
            aria-label="Pick a cheat sheet"
            className="ml-auto min-w-0 max-w-[46%] bg-surface-container-high border border-outline-variant rounded px-2 py-1 font-code-sm text-code-sm text-on-surface-variant"
          >
            {options.map((doc) => (
              <option key={doc.path} value={doc.path}>
                {doc.folder ? `${doc.folder}/${doc.name}` : doc.name}
              </option>
            ))}
          </select>
          <button
            onClick={onClose}
            aria-label="Close cheat sheet"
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
          {!loading && !error && <Markdown onLinkClick={(href) => void handleLink(href)}>{content}</Markdown>}
        </div>

        <div className="px-md py-1.5 border-t border-outline-variant font-code-sm text-code-sm text-outline shrink-0">
          Pick a note above · click any problem link to load it into the editor.
        </div>
      </div>
    </div>
  );
}
