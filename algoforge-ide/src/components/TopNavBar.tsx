import type { MouseEventHandler } from 'react';
import { EDITOR_PATH, PRACTICE_PATH } from '../lib/navigation';
import Icon from './Icon';

interface TopNavBarProps {
  fileName: string | null;
  group: number | null;
  onToggleNav: () => void;
  inPractice: boolean;
  onNavigate: MouseEventHandler<HTMLAnchorElement>;
  onCloseEditor?: () => void;
}

export default function TopNavBar({
  fileName,
  group,
  onToggleNav,
  inPractice,
  onNavigate,
  onCloseEditor,
}: TopNavBarProps) {
  return (
    <header className="flex items-center gap-sm md:gap-lg w-full px-3 md:px-md h-12 z-50 bg-background border-b border-outline-variant shrink-0 safe-top safe-left safe-right">
      {!inPractice && (
        <button onClick={onToggleNav} aria-label="Toggle file explorer" className="md:hidden text-on-surface-variant hover:text-primary shrink-0 -ml-1 p-1">
          <Icon name="menu" size={22} />
        </button>
      )}
      <nav aria-label="Workspace" className="flex items-center gap-2 sm:gap-3 md:gap-5 h-full shrink-0">
        <a href="/" onClick={onNavigate} className="text-[17px] md:text-headline-md font-semibold tracking-tight text-primary hover:text-white">
          playground
        </a>
        {[
          { href: EDITOR_PATH, label: 'Editor', current: !inPractice },
          { href: PRACTICE_PATH, label: 'Argo practice', current: inPractice },
        ].map(({ href, label, current }) => (
          <a
            key={href}
            href={href}
            onClick={onNavigate}
            aria-current={current ? 'page' : undefined}
            className={`flex items-center gap-1.5 h-full pt-0.5 border-b-2 text-body-sm font-semibold transition-colors ${
              current ? 'border-blue-400 text-secondary' : 'border-transparent text-on-surface-variant hover:text-secondary'
            }`}
          >
            {href === PRACTICE_PATH && <span aria-hidden="true" className="hidden sm:flex"><Icon name="route" size={18} /></span>}
            {label}
          </a>
        ))}
      </nav>
      {(!inPractice || onCloseEditor) && (
        <div className="hidden md:flex items-center gap-sm min-w-0 text-body-sm">
          <span className="text-primary font-semibold truncate">{fileName ?? 'Select a file'}</span>
          {group != null && (
            <span className="shrink-0 px-1.5 py-0.5 rounded-full bg-surface-container-high border border-outline-variant text-[10px] text-tertiary" title="Problem group">
              group {group}
            </span>
          )}
        </div>
      )}
      {onCloseEditor && (
        <button
          onClick={onCloseEditor}
          aria-label="Close editor"
          title="Close editor (Esc)"
          className="ml-auto flex shrink-0 items-center gap-1.5 px-2 py-1.5 text-sm rounded-lg border border-outline-variant hover:bg-surface-container-high hover:text-white"
        >
          <Icon name="close" size={17} />
          <span className="hidden sm:inline">Close editor</span>
        </button>
      )}
    </header>
  );
}
