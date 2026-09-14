import { useMemo } from 'react';
import ReactMarkdown from 'react-markdown';
import remarkGfm from 'remark-gfm';

interface MarkdownProps {
  children: string;
  /**
   * Called instead of navigating when a link is clicked. Without it links are
   * rendered as plain text, since the app has nowhere to navigate to.
   */
  onLinkClick?: (href: string | undefined) => void;
}

type Node = { children?: React.ReactNode };

/** Flatten a heading's children back to plain text, for anchor ids. */
function textOf(node: React.ReactNode): string {
  if (node == null || typeof node === 'boolean') return '';
  if (typeof node === 'string' || typeof node === 'number') return String(node);
  if (Array.isArray(node)) return node.map(textOf).join('');
  const props = (node as { props?: { children?: React.ReactNode } }).props;
  return props ? textOf(props.children) : '';
}

/**
 * Anchor id for a heading. Must stay in sync with the outline builder in
 * RoadmapPage so its links find the headings.
 */
export function slugify(text: string): string {
  return text
    .toLowerCase()
    .replace(/[^\w\s\u4e00-\u9fff-]/g, '')
    .trim()
    .replace(/\s+/g, '-');
}

/** Pull the raw text and language out of the `<code>` inside a `<pre>`. */
function readCodeBlock(children: React.ReactNode): { code: string; lang: string | null } {
  const child = Array.isArray(children) ? children[0] : children;
  const props = (child as { props?: { className?: string; children?: React.ReactNode } })?.props;
  return {
    code: String(props?.children ?? '').replace(/\n$/, ''),
    lang: /language-([\w+#-]+)/.exec(props?.className ?? '')?.[1] ?? null,
  };
}

/**
 * Rendered markdown in the app's theme, shared by the roadmap viewer and the
 * solution preview.
 */
export default function Markdown({ children, onLinkClick }: MarkdownProps) {
  const components = useMemo(
    () => ({
      h1: ({ children }: Node) => (
        <h1
          id={slugify(textOf(children))}
          className="font-headline-md text-headline-md font-semibold text-primary mt-lg mb-sm first:mt-0 scroll-mt-4"
        >
          {children}
        </h1>
      ),
      h2: ({ children }: Node) => (
        <h2
          id={slugify(textOf(children))}
          className="font-headline-sm text-headline-sm font-semibold text-on-surface mt-lg mb-sm pb-1 border-b border-outline-variant/60 scroll-mt-4"
        >
          {children}
        </h2>
      ),
      h3: ({ children }: Node) => (
        <h3
          id={slugify(textOf(children))}
          className="font-body-sm text-body-sm font-bold text-tertiary mt-md mb-xs uppercase tracking-wide scroll-mt-4"
        >
          {children}
        </h3>
      ),
      h4: ({ children }: Node) => (
        <h4 className="font-body-sm text-body-sm font-bold text-secondary mt-md mb-xs">{children}</h4>
      ),
      p: ({ children }: Node) => (
        <p className="text-body-sm text-on-surface-variant leading-relaxed my-sm">{children}</p>
      ),
      ul: ({ children }: Node) => (
        <ul className="list-disc pl-6 space-y-1 my-sm text-body-sm text-on-surface-variant">{children}</ul>
      ),
      ol: ({ children }: Node) => (
        <ol className="list-decimal pl-6 space-y-1 my-sm text-body-sm text-on-surface-variant">{children}</ol>
      ),
      li: ({ children }: Node) => <li className="marker:text-outline leading-relaxed">{children}</li>,
      blockquote: ({ children }: Node) => (
        <blockquote className="border-l-2 border-primary/50 bg-surface-container-high/40 pl-md py-xs my-sm text-on-surface-variant">
          {children}
        </blockquote>
      ),
      hr: () => <hr className="my-lg border-outline-variant/50" />,
      strong: ({ children }: Node) => <strong className="font-bold text-on-surface">{children}</strong>,
      table: ({ children }: Node) => (
        <div className="overflow-x-auto custom-scrollbar my-md">
          <table className="border-collapse w-full text-code-sm font-code-sm">{children}</table>
        </div>
      ),
      th: ({ children }: Node) => (
        <th className="border border-outline-variant/60 bg-surface-container-high px-2 py-1 text-left font-bold text-on-surface">
          {children}
        </th>
      ),
      td: ({ children }: Node) => (
        <td className="border border-outline-variant/60 px-2 py-1 align-top text-on-surface-variant">{children}</td>
      ),
      // Fenced blocks are rendered here (not in `code`) so a whole solution
      // doesn't get the inline-code pill treatment.
      pre: ({ children }: Node) => {
        const { code, lang } = readCodeBlock(children);
        return (
          <div className="relative my-md">
            {lang && (
              <span className="absolute right-2 top-1.5 font-label-caps text-[9px] uppercase tracking-wider text-outline">
                {lang}
              </span>
            )}
            <pre className="overflow-x-auto custom-scrollbar rounded-lg border border-outline-variant/60 bg-surface-container-high/60 px-md py-sm">
              <code className="font-code-sm text-code-sm text-on-surface-variant whitespace-pre">{code}</code>
            </pre>
          </div>
        );
      },
      code: ({ children }: Node) => (
        <code className="px-1 py-0.5 rounded bg-surface-container-high border border-outline-variant/40 font-code-sm text-code-sm text-tertiary-fixed">
          {children}
        </code>
      ),
      a: ({ children, href }: Node & { href?: string }) =>
        onLinkClick ? (
          <a
            href={href}
            onClick={(e) => {
              e.preventDefault();
              onLinkClick(href);
            }}
            title={href}
            className="text-primary underline decoration-primary/40 underline-offset-2 hover:decoration-primary hover:bg-primary/10 rounded px-0.5 cursor-pointer"
          >
            {children}
          </a>
        ) : (
          <span className="text-primary" title={href}>
            {children}
          </span>
        ),
    }),
    [onLinkClick]
  );

  return (
    <ReactMarkdown remarkPlugins={[remarkGfm]} components={components}>
      {children}
    </ReactMarkdown>
  );
}
