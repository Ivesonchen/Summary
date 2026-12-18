import { fromMarkdown } from 'mdast-util-from-markdown';
import { toString } from 'mdast-util-to-string';
import { visit } from 'unist-util-visit';
import type { ProblemLanguage, ProblemNode, Section, TreeNode } from '../types';

export const ROADMAP_DOC = 'Cheatsheets/Interview-Problem-Categories.md';

export type ProblemTarget = {
  problem: ProblemNode;
  language?: ProblemLanguage;
};

export function selectSolution({ problem, language }: ProblemTarget): ProblemLanguage {
  if (language) return language;
  if (problem.path.startsWith('Companies/')) {
    const lesson = problem.languages.find((file) => file.path === `${problem.path}/solution.md`);
    if (lesson) return lesson;
  }
  return problem.languages.find((file) => file.ext === 'java') ?? problem.languages[0];
}

export type RoadmapProblem = {
  path: string;
  title: string;
  topic: string | null;
  target: ProblemTarget | null;
};

export type PracticeGroup = {
  title: string;
  problems: RoadmapProblem[];
};

export type RoadmapSection = PracticeGroup & {
  translation: string;
  signals: string;
  techniques: string;
};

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

export function indexProblems(sections: Section[]): Map<string, ProblemNode> {
  const index = new Map<string, ProblemNode>();
  function walk(nodes: TreeNode[]) {
    for (const node of nodes) {
      if (node.type === 'problem') index.set(node.path, node);
      else if (node.type === 'folder') walk(node.children);
    }
  }
  for (const section of sections) walk(section.children);
  return index;
}

export function groupCompanyProblems(index: ReadonlyMap<string, ProblemNode>): PracticeGroup[] {
  const companies = new Map<string, PracticeGroup>();
  for (const problem of index.values()) {
    const [root, company, exercise] = problem.path.split('/', 3);
    if (root !== 'Companies' || !company || !exercise) continue;
    let group = companies.get(company);
    if (!group) {
      group = { title: company, problems: [] };
      companies.set(company, group);
    }
    group.problems.push({
      path: problem.path,
      title: problem.name,
      topic: null,
      target: { problem, language: selectSolution({ problem }) },
    });
  }
  return [...companies.values()].sort((a, b) => a.title.localeCompare(b.title));
}

export function resolveProblemLink(
  index: ReadonlyMap<string, ProblemNode>,
  repoPath: string
): ProblemTarget | null {
  const folder = index.get(repoPath);
  if (folder) return { problem: folder };

  const problem = index.get(repoPath.substring(0, repoPath.lastIndexOf('/')));
  if (!problem) return null;
  const language = problem.languages.find((entry) => entry.path === repoPath);
  if (language) return { problem, language };

  // Older links still name solution.java after the move to Markdown write-ups.
  return repoPath.endsWith('/solution.java') ? { problem } : null;
}

export function parseRoadmap(markdown: string, index: ReadonlyMap<string, ProblemNode>): RoadmapSection[] {
  const sections: RoadmapSection[] = [];
  const seen = new Set<string>();
  let topic: string | null = null;

  for (const block of fromMarkdown(markdown).children) {
    if (block.type === 'heading') {
      if (block.depth === 2) {
        const heading = toString(block).trim().replace(/^\d+\.\s*/, '');
        const [title, translation = ''] = heading.split(/\s*—+\s*/, 2);
        sections.push({ title, translation, signals: '', techniques: '', problems: [] });
        seen.clear();
        topic = null;
      } else if (block.depth === 3) {
        topic = toString(block).trim();
      }
      continue;
    }

    const section = sections[sections.length - 1];
    if (!section) continue;
    if (block.type === 'paragraph') {
      const text = block.children.map((part) => (part.type === 'break' ? '\n' : toString(part))).join('');
      for (const line of text.split(/\n|(?=Core techniques\b)/i)) {
        const match = /^(Signals|Core techniques)\b[^:：]*[:：]\s*(.+)$/i.exec(line.trim());
        if (!match) continue;
        if (match[1].toLowerCase() === 'signals') section.signals = match[2];
        else section.techniques = match[2];
      }
    }

    visit(block, 'link', (link) => {
      if (/^(?:[a-z][\w+.-]*:|\/\/|#)/i.test(link.url)) return;
      const repoPath = resolveDocLink(ROADMAP_DOC, link.url);
      const target = resolveProblemLink(index, repoPath);
      const path = target?.problem.path ?? /^(.+)\/solution\.[^/]+$/i.exec(repoPath)?.[1];
      if (!path || seen.has(path)) return;
      seen.add(path);
      const title = target?.problem.name ?? toString(link).trim();
      section.problems.push({ path, title, topic, target });
    });
  }

  return sections.filter((section) => section.problems.length > 0);
}

export function roadmapProgress(
  sections: readonly PracticeGroup[],
  donePaths: ReadonlySet<string>
): { completed: number; total: number } {
  const paths = new Set(sections.flatMap((section) => section.problems.map((problem) => problem.path)));
  return { completed: [...paths].filter((path) => donePaths.has(path)).length, total: paths.size };
}
