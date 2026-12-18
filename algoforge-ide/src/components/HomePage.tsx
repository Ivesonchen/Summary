import type { MouseEventHandler } from 'react';
import { destinations, type Destination } from '../lib/navigation';
import MobiusStrip from './MobiusStrip';
import styles from './HomePage.module.css';

const marks = {
  practice: <path d="m13 14-10 10 10 10m22-20 10 10-10 10M28.5 8l-9 32" />,
  english: (
    <text x="24" y="36" fill="currentColor" stroke="none" fontSize="35" textAnchor="middle" letterSpacing="-1.6">
      Aa
    </text>
  ),
  design: <path d="M24 6 44 16 24 26 4 16Z M4 24l20 10 20-10M4 32l20 10 20-10" />,
};

function Mark({ page }: { page: Destination }) {
  return (
    <svg
      aria-hidden="true"
      viewBox="0 0 48 48"
      fill="none"
      stroke="currentColor"
      strokeWidth="2.8"
      strokeLinecap="round"
      strokeLinejoin="round"
    >
      {marks[page]}
    </svg>
  );
}

interface HomePageProps {
  page: 'home' | 'english' | 'design';
  onNavigate: MouseEventHandler<HTMLAnchorElement>;
}

export default function HomePage({ page, onNavigate }: HomePageProps) {
  return (
    <div className={styles.canvas}>
      <header className={styles.header}>
        <div className={styles.bar}>
          {page === 'home' ? (
            <h1 className={styles.brand}>playground</h1>
          ) : (
            <a className={styles.brand} href="/" onClick={onNavigate}>playground</a>
          )}
        </div>
      </header>
      <main className={styles.body}>
        {page === 'home' ? (
          <div className={styles.launcher}>
            <MobiusStrip />
            <nav aria-label="playground">
              {destinations.map(({ page, href, label }) => (
                <a key={page} href={href} aria-label={label} onClick={onNavigate}>
                  <Mark page={page} />
                </a>
              ))}
            </nav>
          </div>
        ) : (
          <div className={styles.preview} lang="zh-CN">
            <Mark page={page} />
            <h1>即将开放</h1>
            <a href="/" onClick={onNavigate}>返回首页</a>
          </div>
        )}
      </main>
    </div>
  );
}
