#!/usr/bin/env node
/**
 * Convert Categories/<Category>/<Problem>/solution.java into README.md files.
 *
 * The leading comment blocks of each Java file are extracted as the problem
 * description / approach notes; the remaining source is emitted as the example
 * solution in a fenced java block (mirrors the layout used under Companies/).
 *
 * Usage:
 *   node scripts/java-to-readme.mjs            # dry run, prints a summary
 *   node scripts/java-to-readme.mjs --write    # write README.md files
 *   node scripts/java-to-readme.mjs --write --delete-java   # also remove solution.java
 */

import { readFile, writeFile, readdir, rm, stat } from 'node:fs/promises';
import { join, basename, dirname } from 'node:path';
import { fileURLToPath } from 'node:url';

const REPO_ROOT = join(dirname(fileURLToPath(import.meta.url)), '..');
const CATEGORIES_DIR = join(REPO_ROOT, 'Categories');

const args = process.argv.slice(2);
const WRITE = args.includes('--write');
const DELETE_JAVA = args.includes('--delete-java');
const PREVIEW = args.includes('--preview') ? args[args.indexOf('--preview') + 1] : null;

const GROUP_LABEL = {
  1: '1 - Basic',
  2: '2 - Medium',
  3: '3 - Hard',
  4: '4 - Advanced',
};

/** Recursively collect every solution.java path under Categories/. */
async function findSolutions(dir) {
  const found = [];
  for (const entry of await readdir(dir, { withFileTypes: true })) {
    const full = join(dir, entry.name);
    if (entry.isDirectory()) {
      found.push(...(await findSolutions(full)));
    } else if (entry.name === 'solution.java') {
      found.push(full);
    }
  }
  return found;
}

/**
 * Split the source into its leading comment blocks and the remaining code.
 * Returns { blocks: string[], code: string }.
 */
function splitLeadingComments(source) {
  let i = 0;
  const blocks = [];

  while (i < source.length) {
    // Skip whitespace between comment blocks.
    while (i < source.length && /\s/.test(source[i])) i++;

    if (source.startsWith('/*', i)) {
      const end = source.indexOf('*/', i + 2);
      if (end === -1) break;
      blocks.push(cleanBlockComment(source.slice(i, end + 2)));
      i = end + 2;
      continue;
    }

    if (source.startsWith('//', i)) {
      const lines = [];
      while (i < source.length) {
        const lineEnd = source.indexOf('\n', i);
        const line = (lineEnd === -1 ? source.slice(i) : source.slice(i, lineEnd)).trim();
        if (!line.startsWith('//')) break;
        lines.push(line.replace(/^\/+\s?/, ''));
        i = lineEnd === -1 ? source.length : lineEnd + 1;
      }
      blocks.push(lines.join('\n').trim());
      continue;
    }

    break;
  }

  return { blocks: blocks.filter(Boolean), code: source.slice(i).trim() };
}

/** Strip the /* *\/ delimiters and the per-line leading asterisks. */
function cleanBlockComment(raw) {
  const body = raw.replace(/^\/\*+/, '').replace(/\*+\/$/, '');
  const lines = body.split('\n').map((line) => line.replace(/^\s*\*+\s?/, ''));
  while (lines.length && !lines[0].trim()) lines.shift();
  while (lines.length && !lines[lines.length - 1].trim()) lines.pop();
  return lines.map((line) => line.trimEnd()).join('\n');
}

const URL_RE = /https?:\/\/[^\s)*]+/g;

/** A block that carries nothing but links is metadata, not a description. */
function isLinkOnly(block) {
  return block.replace(URL_RE, '').replace(/[\s\-–—:|]/g, '') === '';
}

const SECTION_RE =
  /^(assumptions?|examples?|constraints?|follow[ -]?ups?|notes?|input|output|explanation|clarifications?|corner cases?)\s*:?$/i;

/** Lines that must keep their original spacing: diagrams, samples, signatures. */
function isPreformatted(line) {
  const trimmed = line.trim();
  if (!trimmed) return false;
  if (/^\s{2,}\S/.test(line)) return true; // indented block
  if (/\S {3,}\S/.test(line)) return true; // column-aligned diagram row
  if (/^[|/\\+\-=*_.]+$/.test(trimmed)) return true; // pure box drawing
  if (/(-->|->|=>)/.test(trimmed)) return true;
  if (/^[\w.\[\]]+\s*=/.test(trimmed)) return true;
  if (/[{}[\]]/.test(trimmed)) return true;
  return false;
}

/**
 * Java comments are plain text with hard line breaks. Render them as markdown:
 * known section keywords become bold headings, diagram/sample lines are fenced
 * so they survive verbatim, and prose lines are merged into paragraphs.
 */
function renderComment(block) {
  const normalized = block.replace(/[\u200b\u200e\u200f\ufeff]/g, '');

  // Already authored as markdown - leave it alone.
  if (/^\s{0,3}(#{1,6} |[-*+] |\d+\. |```|\|)/m.test(normalized)) {
    return normalized.trim();
  }

  const out = [];
  let paragraph = [];
  let pre = [];
  let bullets = [];
  let inSection = false;

  const flushParagraph = () => {
    if (!paragraph.length) return;
    out.push(paragraph.join(' '), '');
    paragraph = [];
  };

  const flushBullets = () => {
    if (!bullets.length) return;
    out.push(...bullets.map((b) => `- ${b}`), '');
    bullets = [];
  };

  const flushPre = () => {
    while (pre.length && !pre[pre.length - 1].trim()) pre.pop();
    if (!pre.length) return;
    out.push('```text', ...pre, '```', '');
    pre = [];
  };

  const flushAll = () => {
    flushPre();
    flushParagraph();
    flushBullets();
  };

  for (const raw of normalized.split('\n')) {
    const line = raw.replace(/\s+$/, '');
    const trimmed = line.trim();

    if (!trimmed) {
      if (pre.length) pre.push('');
      else flushAll();
      continue;
    }

    if (SECTION_RE.test(trimmed)) {
      flushAll();
      out.push(`**${trimmed.replace(/:$/, '')}**`, '');
      inSection = true;
      continue;
    }

    if (isPreformatted(line)) {
      flushParagraph();
      flushBullets();
      pre.push(line);
      continue;
    }

    flushPre();

    if (inSection) {
      // Inside Assumptions/Examples/... each source line is its own item; a
      // wrapped continuation (starts lowercase) folds into the previous item.
      if (bullets.length && /^[a-z,)]/.test(trimmed)) {
        bullets[bullets.length - 1] += ` ${trimmed}`;
      } else {
        bullets.push(trimmed);
      }
      continue;
    }

    paragraph.push(trimmed);
  }

  flushAll();

  return out.join('\n').replace(/\n{3,}/g, '\n\n').trim();
}

function buildReadme({ title, category, group, sources, description, notes, code }) {
  const rows = [['Category', category]];
  if (group != null) rows.push(['Group', GROUP_LABEL[group] ?? String(group)]);
  if (sources.length) rows.push(['Source', sources.map((u) => `<${u}>`).join('<br>')]);

  const parts = [
    `# ${title}`,
    '',
    '| Field | Value |',
    '| --- | --- |',
    ...rows.map(([k, v]) => `| ${k} | ${v} |`),
    '',
    '## Problem',
    '',
    description || '_Description not captured in the original source file._',
    '',
  ];

  if (notes) {
    parts.push('## Approach', '', notes, '');
  }

  parts.push('## Solution', '', '```java', code, '```', '');

  return parts.join('\n').replace(/\n{3,}/g, '\n\n');
}

async function readJsonIfPresent(path) {
  try {
    await stat(path);
    return JSON.parse(await readFile(path, 'utf8'));
  } catch {
    return null;
  }
}

async function main() {
  const solutions = await findSolutions(CATEGORIES_DIR);
  const stats = { total: solutions.length, noDescription: [], mojibake: [] };

  for (const javaPath of solutions) {
    const folder = dirname(javaPath);
    const title = basename(folder);
    const category = basename(dirname(folder));

    const source = (await readFile(javaPath, 'utf8')).replace(/^\uFEFF/, '').replace(/\r\n/g, '\n');
    if (source.includes('\uFFFD')) stats.mojibake.push(javaPath);

    const { blocks, code } = splitLeadingComments(source);

    const sources = [...new Set([...source.matchAll(URL_RE)].map((m) => m[0].replace(/[.,]+$/, '')))];
    const textBlocks = blocks.filter((b) => !isLinkOnly(b));

    let description = textBlocks.length ? renderComment(textBlocks[0]) : '';
    // Many comments repeat the problem name on the first line - the H1 covers it.
    const normalize = (s) => s.toLowerCase().replace(/[^a-z0-9]/g, '');
    const [firstLine, ...restLines] = description.split('\n');
    if (firstLine && normalize(firstLine) === normalize(title)) {
      description = restLines.join('\n').trim();
    }

    let noteBlocks = textBlocks.slice(1);

    // Some files put their write-up below the first class instead of at the top.
    if (!description) {
      stats.noDescription.push(javaPath);
      noteBlocks = [...code.matchAll(/\/\*[\s\S]*?\*\//g)]
        .map((m) => cleanBlockComment(m[0]))
        .filter((b) => !isLinkOnly(b) && b.split(/\s+/).length >= 8);
    }

    const notes = noteBlocks
      .map((b) => renderComment(b))
      .filter(Boolean)
      .join('\n\n');

    const meta = await readJsonIfPresent(join(folder, 'meta.json'));

    const readme = buildReadme({
      title,
      category,
      group: meta?.group,
      sources,
      description,
      notes,
      code: code || source.trim(),
    });

    if (PREVIEW && javaPath.toLowerCase().includes(PREVIEW.toLowerCase())) {
      console.log(`===== ${javaPath}\n${readme}`);
    }

    if (WRITE) {
      await writeFile(join(folder, 'README.md'), readme, 'utf8');
      if (DELETE_JAVA) await rm(javaPath);
    }
  }

  console.log(`${WRITE ? 'Converted' : 'Would convert'} ${stats.total} solution.java files.`);
  console.log(`Without an extractable description: ${stats.noDescription.length}`);
  for (const p of stats.noDescription.slice(0, 20)) console.log(`  - ${p.replace(REPO_ROOT + '\\', '')}`);
  if (stats.mojibake.length) {
    console.log(`Files containing invalid UTF-8 sequences: ${stats.mojibake.length}`);
    for (const p of stats.mojibake.slice(0, 20)) console.log(`  - ${p.replace(REPO_ROOT + '\\', '')}`);
  }
  if (!WRITE) console.log('\nDry run only. Re-run with --write (and --delete-java) to apply.');
}

main().catch((err) => {
  console.error(err);
  process.exit(1);
});
