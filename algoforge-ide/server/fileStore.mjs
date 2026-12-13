// File source abstraction: serves the algorithm file tree and file contents from
// either the local disk (dev) or Azure Blob Storage (cloud), chosen via FILE_SOURCE.
//
//   FILE_SOURCE=disk  (default) -> reads from LOCAL_REPO_ROOT / the repo checkout
//   FILE_SOURCE=blob            -> reads from an Azure Blob container
//
// Both backends expose the same interface: getTree() and getFile(relPath).

import fs from 'node:fs';
import path from 'node:path';
import { fileURLToPath } from 'node:url';

const __dirname = path.dirname(fileURLToPath(import.meta.url));

// File extensions we consider "algorithm source" files.
export const SOURCE_EXT = new Set(['.java', '.py', '.ts', '.js', '.tsx', '.jsx', '.cpp', '.c', '.go']);

// Markdown notes (cheatsheets, roadmaps) surfaced read-only through /api/doc.
export const DOC_EXT = new Set(['.md']);

// A problem's solution is either plain source (`solution.java`) or a markdown
// write-up that embeds the code (`solution.md`): problem statement, approach
// notes and a fenced block under a "## Solution" heading. Markdown solutions
// are opened and saved whole; the fence only tells us which language the
// embedded code is, so the playground can start in the same one.
const MD_EXT = 'md';
const SOLUTION_EXT = new Set([...[...SOURCE_EXT].map((e) => e.slice(1)), MD_EXT]);

const SOLUTION_HEADING = /^#{1,6}[ \t]*solution\b.*$/im;

// Fenced-block language tags mapped to the extension the editor/sandbox uses.
const FENCE_EXT = {
  java: 'java',
  python: 'py',
  py: 'py',
  javascript: 'js',
  js: 'js',
  typescript: 'ts',
  ts: 'ts',
  cpp: 'cpp',
  'c++': 'cpp',
  c: 'c',
  go: 'go',
};

/**
 * Slice the markdown from the "## Solution" heading up to the next heading.
 * Headings inside a fenced block don't end the section: these write-ups often
 * keep markdown-looking notes inside the Java comments of the solution itself.
 */
function solutionSection(markdown) {
  const heading = SOLUTION_HEADING.exec(markdown);
  if (!heading) return null;
  const start = heading.index + heading[0].length;
  const rest = markdown.slice(start);

  let offset = 0;
  let openFence = null;
  for (const line of rest.split('\n')) {
    const ticks = /^(`{3,})/.exec(line);
    if (openFence) {
      if (ticks && line.trim() === ticks[1] && ticks[1].length >= openFence.length) openFence = null;
    } else if (ticks) {
      openFence = ticks[1];
    } else if (/^#{1,6}[ \t]+\S/.test(line)) {
      return { start, body: rest.slice(0, offset) };
    }
    offset += line.length + 1;
  }
  return { start, body: rest };
}

/**
 * The extension of the code embedded under a markdown solution's "## Solution"
 * heading (e.g. 'java'), or null when there is no recognizable fenced block.
 */
export function markdownCodeExt(markdown) {
  const section = solutionSection(markdown);
  if (!section) return null;
  const fence = /^(`{3,})([\w+#-]*)[ \t]*\r?\n[\s\S]*?^\1[ \t]*$/m.exec(section.body);
  if (!fence) return null;
  return FENCE_EXT[fence[2].toLowerCase()] ?? null;
}

// Folders never surfaced in the explorer (disk walk only).
const IGNORED = new Set([
  'node_modules',
  '.git',
  'venv',
  '.venv',
  'dist',
  '__pycache__',
  'algoforge-ide', // don't list the IDE itself
]);

// Top-level sections shown in the explorer, in display order. Each section is a
// top-level folder in the repo (Categories, Companies, Design, Random). Sections
// that currently hold no source files (e.g. an empty Random) are still displayed.
const SECTIONS = (process.env.SECTIONS || 'Categories,Companies,Design,Random')
  .split(',')
  .map((s) => s.trim())
  .filter(Boolean);

/** Error carrying an HTTP status for the route layer to surface. */
export class FileError extends Error {
  constructor(message, status) {
    super(message);
    this.status = status;
  }
}

// Allowed solution extensions and minimal starter content per language.
const EXT_STARTERS = {
  java: 'import java.util.*;\n\npublic class Main {\n    public static void main(String[] args) {\n        Scanner sc = new Scanner(System.in);\n        // your solution here\n    }\n}\n',
  py: 'import sys\n\ndef main():\n    data = sys.stdin.read().split()\n    # your solution here\n\nmain()\n',
  js: "const input = require('fs').readFileSync(0, 'utf8').trim();\n// your solution here\n",
  ts: "declare function require(name: string): any;\n\nconst input: string = require('fs').readFileSync(0, 'utf8').trim();\n// your solution here\n",
  cpp: '#include <bits/stdc++.h>\nusing namespace std;\n\nint main() {\n    // your solution here\n    return 0;\n}\n',
  c: '#include <stdio.h>\n\nint main() {\n    // your solution here\n    return 0;\n}\n',
  go: 'package main\n\nimport (\n    "bufio"\n    "fmt"\n    "os"\n)\n\nfunc main() {\n    reader := bufio.NewReader(os.Stdin)\n    _ = reader\n    _ = fmt.Sprint\n}\n',
};

/** Validate a single path segment (folder or problem name). */
function safeSegment(name) {
  const s = String(name || '').trim();
  if (!s || s === '.' || s === '..') return null;
  if (/[\\/]/.test(s) || s.startsWith('.')) return null;
  if (s.length > 120) return null;
  return s;
}

/** Validate that a relative folder path stays within the allowed section tree. */
function safeParentPath(parentPath) {
  const rel = String(parentPath || '').replace(/\\/g, '/').replace(/\/+$/,'').trim();
  if (!rel) return null;
  const segs = rel.split('/');
  if (segs.some((s) => !safeSegment(s))) return null;
  return segs.join('/');
}

/** Parse a "[3] Foo.java" prefix -> { difficulty: 3, display: "Foo.java" }. */
function parseName(fileName) {
  const m = fileName.match(/^\[(\d+)\]\s*(.+)$/);
  if (m) return { difficulty: Number(m[1]), display: m[2] };
  return { difficulty: null, display: fileName };
}

/**
 * Recognize solution files. Matches the canonical `solution.<ext>` as well as
 * named variants `solution.<variant>.<ext>` (e.g. `solution.optimized.py`),
 * which lets a problem hold multiple solutions per language.
 * Returns { ext, variant } or null when the file is not a solution.
 */
function parseSolutionFile(fileName) {
  const ext = path.extname(fileName).toLowerCase().slice(1);
  if (!SOLUTION_EXT.has(ext)) return null;
  const base = fileName.slice(0, -(ext.length + 1)); // strip ".<ext>"
  const lower = base.toLowerCase();
  if (lower === 'solution') return { ext, variant: null };
  if (lower.startsWith('solution.')) return { ext, variant: base.slice('solution.'.length) };
  return null;
}

/**
 * The /api/file payload. Markdown solutions are returned whole; `codeExt`
 * tells the client which language the embedded "## Solution" block is, so the
 * playground can open in the same one.
 */
function buildFilePayload(relPath, content, ext) {
  if (ext !== MD_EXT) return { path: relPath, content, ext };
  return { path: relPath, content, ext, codeExt: markdownCodeExt(content) };
}

const byName = (a, b) => a.name.localeCompare(b.name, undefined, { numeric: true });


/** Convert a Map of tree nodes into sorted (folders first) arrays. */
function toNodes(map) {
  const dirs = [];
  const files = [];
  for (const node of map.values()) {
    if (node.type === 'folder') {
      dirs.push({ type: 'folder', name: node.name, path: node.path, children: toNodes(node.children) });
    } else {
      files.push(node);
    }
  }
  dirs.sort(byName);
  files.sort(byName);
  return [...dirs, ...files];
}

/** Build a nested folder/file tree from a flat list of POSIX relative paths. */
function buildTreeFromPaths(paths) {
  const root = new Map();
  for (const rel of paths) {
    const parts = rel.split('/');
    let level = root;
    for (let i = 0; i < parts.length; i++) {
      const part = parts[i];
      const isFile = i === parts.length - 1;
      if (isFile) {
        const ext = path.extname(part).toLowerCase();
        const { difficulty, display } = parseName(part);
        level.set(part, {
          type: 'file',
          name: part,
          display,
          path: rel,
          ext: ext.slice(1),
          difficulty,
        });
      } else {
        if (!level.has(part)) {
          level.set(part, {
            type: 'folder',
            name: part,
            path: parts.slice(0, i + 1).join('/'),
            children: new Map(),
          });
        }
        level = level.get(part).children;
      }
    }
  }
  return collapseProblems(toNodes(root));
}

/**
 * Collapse each "problem folder" (a folder directly containing one or more
 * solution files) into a single `problem` node carrying the available
 * languages. This makes each algorithm a single explorer entry with a language
 * switcher instead of a folder of loose files.
 */
function collapseProblems(nodes) {
  const out = [];
  for (const node of nodes) {
    if (node.type !== 'folder') {
      out.push(node);
      continue;
    }
    const solutionFiles = node.children.filter(
      (c) => c.type === 'file' && parseSolutionFile(c.name)
    );
    if (solutionFiles.length > 0) {
      const languages = solutionFiles
        .map((f) => {
          const { ext, variant } = parseSolutionFile(f.name);
          return { ext, path: f.path, variant, name: f.name };
        })
        .sort((a, b) => {
          // Canonical solutions first, then variants; ties broken by ext then variant.
          if (!a.variant && b.variant) return -1;
          if (a.variant && !b.variant) return 1;
          if (a.ext !== b.ext) return a.ext.localeCompare(b.ext);
          return (a.variant || '').localeCompare(b.variant || '');
        });
      out.push({ type: 'problem', name: node.name, path: node.path, languages });
    } else {
      out.push({ ...node, children: collapseProblems(node.children) });
    }
  }
  return out;
}


/**
 * Memoize an async loader. Concurrent callers share one in-flight load. Once a
 * value exists, callers get it immediately and a value older than `ttlMs`
 * triggers a background refresh. invalidate() drops the value, so the next
 * caller waits for a load that starts after the invalidation.
 */
function staleWhileRevalidate(load, ttlMs) {
  let value;
  let loadedAt = 0;
  let pending = null;
  let generation = 0;

  const refresh = () => {
    if (pending) return pending;
    const gen = generation;
    const p = load()
      .then((v) => {
        if (gen === generation) {
          value = v;
          loadedAt = Date.now();
        }
        return v;
      })
      .finally(() => {
        if (pending === p) pending = null;
      });
    pending = p;
    return p;
  };

  return {
    async get() {
      if (loadedAt === 0) return refresh();
      if (Date.now() - loadedAt >= ttlMs) {
        refresh().catch((err) => console.error('background refresh failed:', err));
      }
      return value;
    },
    invalidate() {
      generation++;
      value = undefined;
      loadedAt = 0;
      pending = null;
    },
  };
}

const LISTING_TTL_MS = 30000;

/** Base class: shares tree assembly; subclasses provide the raw data. */
class FileStore {
  constructor() {
    this._tree = staleWhileRevalidate(() => this._buildTree(), LISTING_TTL_MS);
    this._docs = staleWhileRevalidate(() => this._buildDocs(), LISTING_TTL_MS);
    // problem folder -> { version, group }. Reading a meta.json is one blob
    // round trip, so a group is only re-read when its meta.json version changes.
    this._groupCache = new Map();
  }

  /**
   * One pass over the store: { sourcePaths, metaVersions }, where metaVersions
   * maps each problem folder that has a meta.json to a value that changes
   * whenever that meta.json changes (etag / mtime).
   */
  async listTreeEntries() {
    throw new Error('not implemented');
  }
  async getFile() {
    throw new Error('not implemented');
  }
  async listDocPaths() {
    throw new Error('not implemented');
  }
  async getDoc() {
    throw new Error('not implemented');
  }
  rootName() {
    return 'Playground';
  }

  /** Markdown notes in the repo, sorted with the roadmap-style docs first. */
  getDocs() {
    return this._docs.get();
  }

  async _buildDocs() {
    const paths = await this.listDocPaths();
    return paths
      .map((p) => ({ path: p, name: path.basename(p, '.md'), folder: path.dirname(p) === '.' ? '' : path.dirname(p) }))
      .sort((a, b) => a.path.localeCompare(b.path, undefined, { numeric: true }));
  }

  /** Invalidate the cached tree and doc list (call after any write). */
  invalidateTree() {
    this._tree.invalidate();
    this._docs.invalidate();
  }

  // --- writes (implemented by subclasses) ---
  async writeFile() {
    throw new Error('not implemented');
  }
  async exists() {
    throw new Error('not implemented');
  }

  /**
   * Create a new problem folder under `parentPath` with a starter solution and
   * meta.json. Returns { problemPath, solutionPath }.
   */
  async createProblem({ parentPath, name, group, ext }) {
    const parent = safeParentPath(parentPath);
    if (!parent) throw new FileError('Invalid parent folder', 400);
    if (!SECTIONS.includes(parent.split('/')[0])) throw new FileError('Parent must be within a known section', 400);
    const problemName = safeSegment(name);
    if (!problemName) throw new FileError('Invalid problem name', 400);
    if (!EXT_STARTERS[ext]) throw new FileError(`Unsupported language: ${ext}`, 400);

    const problemPath = `${parent}/${problemName}`;
    const solutionPath = `${problemPath}/solution.${ext}`;
    if (await this.exists(solutionPath)) throw new FileError('A problem with that name already exists', 409);

    await this.writeFile(solutionPath, EXT_STARTERS[ext]);
    const meta = Number.isFinite(Number(group)) ? { group: Number(group) } : {};
    await this.writeFile(`${problemPath}/meta.json`, JSON.stringify(meta, null, 2) + '\n');
    this.invalidateTree();
    return { problemPath, solutionPath };
  }

  /** Add a `solution.<ext>` to an existing problem folder. Returns { solutionPath }. */
  async createSolution({ problemPath, ext }) {
    const prob = safeParentPath(problemPath);
    if (!prob) throw new FileError('Invalid problem path', 400);
    if (!SECTIONS.includes(prob.split('/')[0])) throw new FileError('Path must be within a known section', 400);
    if (!EXT_STARTERS[ext]) throw new FileError(`Unsupported language: ${ext}`, 400);

    const solutionPath = `${prob}/solution.${ext}`;
    if (await this.exists(solutionPath)) throw new FileError('That language already exists for this problem', 409);
    await this.writeFile(solutionPath, EXT_STARTERS[ext]);
    this.invalidateTree();
    return { solutionPath };
  }

  /**
   * Overwrite an existing solution file with new content (the editable left
   * pane). Only paths that resolve to a `solution.<ext>`/`solution.<variant>.<ext>`
   * file inside a known section are accepted. A markdown solution is saved
   * whole, write-up included. Returns { path }.
   */
  async saveSolution({ path: relPath, content }) {
    const clean = safeParentPath(relPath);
    if (!clean) throw new FileError('Invalid path', 400);
    if (!SECTIONS.includes(clean.split('/')[0])) throw new FileError('Path must be within a known section', 400);
    const sol = parseSolutionFile(clean.split('/').pop());
    if (!sol) throw new FileError('Only solution files can be saved here', 400);
    if (typeof content !== 'string') throw new FileError('Missing content', 400);
    await this.writeFile(clean, content);
    this.invalidateTree();
    return { path: clean };
  }

  /**
   * Save the playground code as a new named-variant solution
   * (`solution.<variant>.<ext>`) in an existing problem folder, allowing
   * multiple solutions per language. Fails with 409 if that variant exists.
   * Returns { solutionPath, variant }.
   */
  async saveVariantSolution({ problemPath, ext, variant, content }) {
    const prob = safeParentPath(problemPath);
    if (!prob) throw new FileError('Invalid problem path', 400);
    if (!SECTIONS.includes(prob.split('/')[0])) throw new FileError('Path must be within a known section', 400);
    if (!EXT_STARTERS[ext]) throw new FileError(`Unsupported language: ${ext}`, 400);
    const v = String(variant || '').trim().toLowerCase();
    if (!/^[a-z0-9][a-z0-9-]{0,59}$/.test(v)) {
      throw new FileError('Invalid name (use letters, numbers and dashes)', 400);
    }
    const solutionPath = `${prob}/solution.${v}.${ext}`;
    if (await this.exists(solutionPath)) throw new FileError('A solution with that name already exists', 409);
    await this.writeFile(solutionPath, typeof content === 'string' ? content : EXT_STARTERS[ext]);
    this.invalidateTree();
    return { solutionPath, variant: v };
  }

  /**
   * Save the playground code as a language-typed solution under a problem,
   * auto-naming the file: uses the primary `solution.<ext>` when that language
   * has no solution yet, otherwise the next free `solution.v<N>.<ext>` variant.
   * No prompt required. Returns { solutionPath, variant, ext }.
   */
  async savePlaygroundSolution({ problemPath, ext, content }) {
    const prob = safeParentPath(problemPath);
    if (!prob) throw new FileError('Invalid problem path', 400);
    if (!SECTIONS.includes(prob.split('/')[0])) throw new FileError('Path must be within a known section', 400);
    if (!EXT_STARTERS[ext]) throw new FileError(`Unsupported language: ${ext}`, 400);
    if (typeof content !== 'string') throw new FileError('Missing content', 400);

    let solutionPath = `${prob}/solution.${ext}`;
    let variant = null;
    if (await this.exists(solutionPath)) {
      let n = 2;
      while (await this.exists(`${prob}/solution.v${n}.${ext}`)) n += 1;
      variant = `v${n}`;
      solutionPath = `${prob}/solution.${variant}.${ext}`;
    }
    await this.writeFile(solutionPath, content);
    this.invalidateTree();
    return { solutionPath, variant, ext };
  }

  /**
   * Read the numeric `group` for each problem folder path. Folders without a
   * meta.json have no group and are never fetched. The rest are fetched only
   * when their meta.json version changed, fanning out wide because each one is
   * an independent round trip rather than CPU work.
   */
  async getGroupsForProblems(problemPaths, metaVersions) {
    const groups = new Map();
    const stale = [];
    for (const p of problemPaths) {
      const version = metaVersions.get(p);
      const cached = this._groupCache.get(p);
      if (version === undefined) groups.set(p, null);
      else if (cached && cached.version === version) groups.set(p, cached.group);
      else stale.push(p);
    }

    const batchSize = 64;
    for (let i = 0; i < stale.length; i += batchSize) {
      const batch = stale.slice(i, i + batchSize);
      const metas = await Promise.all(batch.map((p) => this.getMeta(p).catch(() => ({}))));
      batch.forEach((p, idx) => {
        const g = metas[idx] ? metas[idx].group : undefined;
        const group = typeof g === 'number' ? g : null;
        this._groupCache.set(p, { version: metaVersions.get(p), group });
        groups.set(p, group);
      });
    }

    return groups;
  }

  getTree() {
    return this._tree.get();
  }

  async _buildTree() {
    const { sourcePaths, metaVersions } = await this.listTreeEntries();
    const top = buildTreeFromPaths(sourcePaths);

    // Attach the group from meta.json to each problem, then sort by (group, name).
    const problemPaths = [];
    collectProblemPaths(top, problemPaths);
    const groups = await this.getGroupsForProblems(problemPaths, metaVersions);
    finalizeOrder(top, groups);

    // Index the top-level section folders that actually contain source files.
    const byName = new Map();
    for (const node of top) {
      if (node.type === 'folder') byName.set(node.name, node);
    }

    const sections = [];
    const seen = new Set();
    // Emit the known sections first, in configured order (empty ones included).
    for (const name of SECTIONS) {
      const node = byName.get(name);
      sections.push({ name, children: node ? node.children : [] });
      seen.add(name);
    }
    // Append any other top-level folders not covered by the known sections.
    for (const node of top) {
      if (node.type === 'folder' && !seen.has(node.name)) {
        sections.push({ name: node.name, children: node.children });
      }
    }

    return { sections, root: this.rootName() };
  }
}

/** Collect the paths of all problem nodes in a (possibly nested) node list. */
function collectProblemPaths(nodes, out) {
  for (const node of nodes) {
    if (node.type === 'problem') out.push(node.path);
    else if (node.type === 'folder') collectProblemPaths(node.children, out);
  }
}

/** Attach group to problems and sort each sibling list by (folders first, group, name). */
function finalizeOrder(nodes, groups) {
  for (const node of nodes) {
    if (node.type === 'problem') {
      node.group = groups.get(node.path) ?? null;
    } else if (node.type === 'folder') {
      finalizeOrder(node.children, groups);
    }
  }
  nodes.sort(compareTreeNodes);
  return nodes;
}

function compareTreeNodes(a, b) {
  const rank = (n) => (n.type === 'folder' ? 0 : 1); // folders before problems/files
  if (rank(a) !== rank(b)) return rank(a) - rank(b);
  if (a.type === 'problem' && b.type === 'problem') {
    const ga = a.group == null ? Infinity : a.group;
    const gb = b.group == null ? Infinity : b.group;
    if (ga !== gb) return ga - gb;
  }
  return a.name.localeCompare(b.name, undefined, { numeric: true });
}

/** Reads the algorithm files from the local filesystem. */
class DiskFileStore extends FileStore {
  constructor(root) {
    super();
    this.root = root;
  }

  async listTreeEntries() {
    const sourcePaths = [];
    const metaVersions = new Map();
    const walk = (absDir, relDir) => {
      let entries;
      try {
        entries = fs.readdirSync(absDir, { withFileTypes: true });
      } catch {
        return;
      }
      for (const entry of entries) {
        if (entry.name.startsWith('.')) continue;
        if (IGNORED.has(entry.name)) continue;
        const rel = relDir ? `${relDir}/${entry.name}` : entry.name;
        const abs = path.join(absDir, entry.name);
        if (entry.isDirectory()) {
          walk(abs, rel);
        } else if (entry.isFile()) {
          const ext = path.extname(entry.name).toLowerCase();
          if (SOURCE_EXT.has(ext) || parseSolutionFile(entry.name)) sourcePaths.push(rel);
          else if (entry.name === 'meta.json' && relDir) metaVersions.set(relDir, fs.statSync(abs).mtimeMs);
        }
      }
    };
    walk(this.root, '');
    return { sourcePaths, metaVersions };
  }

  /** All syncable files (source solutions + meta.json), for GitHub sync. */
  async listAllPaths() {
    const out = [];
    const walk = (absDir, relDir) => {
      let entries;
      try {
        entries = fs.readdirSync(absDir, { withFileTypes: true });
      } catch {
        return;
      }
      for (const entry of entries) {
        if (entry.name.startsWith('.')) continue;
        if (IGNORED.has(entry.name)) continue;
        const rel = relDir ? `${relDir}/${entry.name}` : entry.name;
        if (entry.isDirectory()) {
          walk(path.join(absDir, entry.name), rel);
        } else if (entry.isFile()) {
          const ext = path.extname(entry.name).toLowerCase();
          if (SOURCE_EXT.has(ext) || entry.name === 'meta.json' || parseSolutionFile(entry.name)) out.push(rel);
        }
      }
    };
    walk(this.root, '');
    return out;
  }

  /** Read raw bytes of any file inside the root (for sync). */
  async readRawBytes(relPath) {
    return fs.readFileSync(this._resolveInside(relPath));
  }

  async listDocPaths() {
    const out = [];
    const walk = (absDir, relDir) => {
      let entries;
      try {
        entries = fs.readdirSync(absDir, { withFileTypes: true });
      } catch {
        return;
      }
      for (const entry of entries) {
        if (entry.name.startsWith('.')) continue;
        if (IGNORED.has(entry.name)) continue;
        const rel = relDir ? `${relDir}/${entry.name}` : entry.name;
        if (entry.isDirectory()) walk(path.join(absDir, entry.name), rel);
        else if (entry.isFile() && DOC_EXT.has(path.extname(entry.name).toLowerCase()) && !parseSolutionFile(entry.name))
          out.push(rel);
      }
    };
    walk(this.root, '');
    return out;
  }

  async getDoc(relPath) {
    const ext = path.extname(relPath).toLowerCase();
    if (!DOC_EXT.has(ext)) throw new FileError('Not a markdown document', 400);
    const absPath = this._resolveInside(relPath);
    let stat;
    try {
      stat = fs.statSync(absPath);
    } catch {
      throw new FileError('Not found', 404);
    }
    if (!stat.isFile()) throw new FileError('Not a file', 400);
    return { path: relPath, content: fs.readFileSync(absPath, 'utf8') };
  }

  async getFile(relPath) {
    // Resolve and ensure the result stays inside root (path-traversal guard).
    const absPath = path.resolve(this.root, relPath);
    const rootWithSep = this.root.endsWith(path.sep) ? this.root : this.root + path.sep;
    if (absPath !== this.root && !absPath.startsWith(rootWithSep)) {
      throw new FileError('Invalid path', 400);
    }
    let stat;
    try {
      stat = fs.statSync(absPath);
    } catch {
      throw new FileError('Not found', 404);
    }
    if (!stat.isFile()) throw new FileError('Not a file', 400);
    const ext = path.extname(absPath).toLowerCase();
    const sol = parseSolutionFile(path.basename(absPath));
    if (!SOURCE_EXT.has(ext) && !sol) throw new FileError('Unsupported file type', 400);
    let content;
    try {
      content = fs.readFileSync(absPath, 'utf8');
    } catch {
      throw new FileError('Failed to read file', 500);
    }
    return buildFilePayload(relPath, content, ext.slice(1));
  }

  async getMeta(folderPath) {
    const absPath = path.resolve(this.root, folderPath, 'meta.json');
    const rootWithSep = this.root.endsWith(path.sep) ? this.root : this.root + path.sep;
    if (!absPath.startsWith(rootWithSep)) throw new FileError('Invalid path', 400);
    try {
      return JSON.parse(fs.readFileSync(absPath, 'utf8'));
    } catch {
      return {}; // missing/invalid meta -> no metadata
    }
  }

  _resolveInside(relPath) {
    const absPath = path.resolve(this.root, relPath);
    const rootWithSep = this.root.endsWith(path.sep) ? this.root : this.root + path.sep;
    if (!absPath.startsWith(rootWithSep)) throw new FileError('Invalid path', 400);
    return absPath;
  }

  async exists(relPath) {
    return fs.existsSync(this._resolveInside(relPath));
  }

  async writeFile(relPath, content) {
    const absPath = this._resolveInside(relPath);
    fs.mkdirSync(path.dirname(absPath), { recursive: true });
    fs.writeFileSync(absPath, content, 'utf8');
  }

  rootName() {
    return path.basename(this.root);
  }
}

/** Reads the algorithm files from an Azure Blob Storage container. */
class BlobFileStore extends FileStore {
  constructor(containerClient, rootName) {
    super();
    this.container = containerClient;
    this._rootName = rootName;
  }

  async listTreeEntries() {
    const sourcePaths = [];
    const metaVersions = new Map();
    for await (const blob of this.container.listBlobsFlat()) {
      const name = blob.name; // stored as a POSIX relative path
      if (IGNORED.has(name.split('/')[0])) continue;
      const base = path.basename(name);
      const ext = path.extname(name).toLowerCase();
      if (SOURCE_EXT.has(ext) || parseSolutionFile(base)) sourcePaths.push(name);
      else if (base === 'meta.json' && name.includes('/')) metaVersions.set(path.posix.dirname(name), blob.properties.etag);
    }
    return { sourcePaths, metaVersions };
  }

  /** All syncable files (source solutions + meta.json), for GitHub sync. */
  async listAllPaths() {
    const out = [];
    for await (const blob of this.container.listBlobsFlat()) {
      const name = blob.name;
      const top = name.split('/')[0];
      if (IGNORED.has(top)) continue;
      const ext = path.extname(name).toLowerCase();
      const base = path.basename(name);
      if (SOURCE_EXT.has(ext) || base === 'meta.json' || parseSolutionFile(base)) out.push(name);
    }
    return out;
  }

  /** Read raw bytes of a blob (for sync). */
  async readRawBytes(relPath) {
    return this.container.getBlobClient(relPath).downloadToBuffer();
  }

  async listDocPaths() {
    const out = [];
    for await (const blob of this.container.listBlobsFlat()) {
      const name = blob.name;
      if (!DOC_EXT.has(path.extname(name).toLowerCase())) continue;
      if (parseSolutionFile(path.basename(name))) continue;
      if (IGNORED.has(name.split('/')[0])) continue;
      out.push(name);
    }
    return out;
  }

  async getDoc(relPath) {
    const ext = path.extname(relPath).toLowerCase();
    if (!DOC_EXT.has(ext)) throw new FileError('Not a markdown document', 400);
    try {
      const buffer = await this.container.getBlobClient(relPath).downloadToBuffer();
      return { path: relPath, content: buffer.toString('utf8') };
    } catch (err) {
      if (err.statusCode === 404) throw new FileError('Not found', 404);
      throw new FileError('Failed to read document', 500);
    }
  }

  async getFile(relPath) {
    const ext = path.extname(relPath).toLowerCase();
    const sol = parseSolutionFile(path.basename(relPath));
    if (!SOURCE_EXT.has(ext) && !sol) throw new FileError('Unsupported file type', 400);
    const client = this.container.getBlobClient(relPath);
    try {
      const buffer = await client.downloadToBuffer();
      return buildFilePayload(relPath, buffer.toString('utf8'), ext.slice(1));
    } catch (err) {
      if (err.statusCode === 404) throw new FileError('Not found', 404);
      throw new FileError('Failed to read file', 500);
    }
  }

  async getMeta(folderPath) {
    const blobName = `${folderPath.replace(/\/$/, '')}/meta.json`;
    try {
      const buffer = await this.container.getBlobClient(blobName).downloadToBuffer();
      return JSON.parse(buffer.toString('utf8'));
    } catch {
      return {}; // missing/invalid meta -> no metadata
    }
  }

  async exists(relPath) {
    try {
      return await this.container.getBlobClient(relPath).exists();
    } catch {
      return false;
    }
  }

  async writeFile(relPath, content) {
    const ext = path.extname(relPath).toLowerCase();
    const contentType = ext === '.json' ? 'application/json' : ext === '.md' ? 'text/markdown' : 'text/plain';
    const client = this.container.getBlockBlobClient(relPath);
    const data = Buffer.from(content, 'utf8');
    await client.uploadData(data, { blobHTTPHeaders: { blobContentType: contentType } });
  }

  rootName() {
    return this._rootName;
  }
}

/** Build the configured Azure Blob container client (connection string or managed identity). */
async function createBlobContainerClient() {
  const { BlobServiceClient } = await import('@azure/storage-blob');
  const container = process.env.AZURE_STORAGE_CONTAINER || 'algorithms';
  const connectionString = process.env.AZURE_STORAGE_CONNECTION_STRING;
  const accountUrl = process.env.AZURE_STORAGE_ACCOUNT_URL;

  let service;
  if (connectionString) {
    service = BlobServiceClient.fromConnectionString(connectionString);
  } else if (accountUrl) {
    // Passwordless auth via managed identity / az login (recommended for Azure).
    const { DefaultAzureCredential } = await import('@azure/identity');
    service = new BlobServiceClient(accountUrl, new DefaultAzureCredential());
  } else {
    throw new Error(
      'FILE_SOURCE=blob requires AZURE_STORAGE_CONNECTION_STRING or AZURE_STORAGE_ACCOUNT_URL'
    );
  }
  return service.getContainerClient(container);
}

/** Factory: returns the configured file store (disk by default). */
export async function createFileStore() {
  const source = (process.env.FILE_SOURCE || 'disk').toLowerCase();
  if (source === 'blob') {
    const containerClient = await createBlobContainerClient();
    const rootName = process.env.FILE_ROOT_NAME || 'Playground';
    return new BlobFileStore(containerClient, rootName);
  }
  // Disk: default to the repo checkout (two levels up from server/), overridable.
  const root = process.env.LOCAL_REPO_ROOT || path.resolve(__dirname, '..', '..');
  return new DiskFileStore(root);
}
