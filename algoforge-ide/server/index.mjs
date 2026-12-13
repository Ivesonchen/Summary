import 'dotenv/config';
import express from 'express';
import fs from 'node:fs';
import path from 'node:path';
import { fileURLToPath } from 'node:url';
import { createFileStore, FileError } from './fileStore.mjs';
import { getGitHubConfig, setGitHubConfig, syncToGitHub } from './github.mjs';
import { isSupportedLanguage, runInSandbox } from './piston.mjs';
import { chatCompletion, getAIConfig } from './ai.mjs';
import { copilotLogout, getCopilotStatus, startCopilotLogin } from './copilot.mjs';
import { createStudyStore } from './studyStore.mjs';

const __dirname = path.dirname(fileURLToPath(import.meta.url));

const PORT = process.env.PORT || 3001;

// Cap submitted source size to protect the sandbox (64 KB is generous for a solution).
const MAX_SOURCE_BYTES = 64 * 1024;
const MAX_STDIN_BYTES = 64 * 1024;

const app = express();
app.use(express.json({ limit: '256kb' }));

// CORS: the frontend (Static Web App) is a different origin from this API
// (Container Apps), so browsers require CORS headers. Configure allowed origins
// via ALLOWED_ORIGINS (comma-separated). Use "*" to allow any origin.
const ALLOWED_ORIGINS = (process.env.ALLOWED_ORIGINS || '')
  .split(',')
  .map((s) => s.trim())
  .filter(Boolean);

app.use((req, res, next) => {
  const origin = req.headers.origin;
  const allowAny = ALLOWED_ORIGINS.includes('*');
  if (origin && (allowAny || ALLOWED_ORIGINS.includes(origin))) {
    res.setHeader('Access-Control-Allow-Origin', allowAny ? '*' : origin);
    res.setHeader('Vary', 'Origin');
    res.setHeader('Access-Control-Allow-Methods', 'GET,POST,PUT,DELETE,OPTIONS');
    res.setHeader('Access-Control-Allow-Headers', 'Content-Type');
    res.setHeader('Access-Control-Max-Age', '600');
  }
  if (req.method === 'OPTIONS') return res.sendStatus(204);
  next();
});

// The file store is disk-backed locally and Blob-backed in the cloud (FILE_SOURCE).
const store = await createFileStore();

// Build the tree and doc list at boot, so a cold replica's first request
// joins a load already in flight instead of starting one.
Promise.all([store.getTree(), store.getDocs()]).catch((err) => console.error('cache warm-up failed:', err));

// Study progress store (shared JSON doc), same backing as FILE_SOURCE.
const studyStore = await createStudyStore();

// GET /api/tree -> { categories, companies, root }
app.get('/api/tree', async (_req, res) => {
  try {
    res.json(await store.getTree());
  } catch (err) {
    console.error('tree error:', err);
    res.status(500).json({ error: 'Failed to load file tree' });
  }
});

// GET /api/file?path=Array/[4] 2 Sum.java -> { path, content, ext }
app.get('/api/file', async (req, res) => {
  const relPath = String(req.query.path || '');
  if (!relPath) return res.status(400).json({ error: 'Missing path' });
  try {
    res.json(await store.getFile(relPath));
  } catch (err) {
    if (err instanceof FileError) return res.status(err.status).json({ error: err.message });
    console.error('file error:', err);
    res.status(500).json({ error: 'Failed to read file' });
  }
});

// GET /api/docs -> { docs: [{ path, name, folder }] } (markdown notes, e.g. the practice roadmap).
app.get('/api/docs', async (_req, res) => {
  try {
    res.json({ docs: await store.getDocs() });
  } catch (err) {
    console.error('docs error:', err);
    res.status(500).json({ error: 'Failed to list documents' });
  }
});

// GET /api/doc?path=Cheatsheets/Interview-Problem-Categories.md -> { path, content }.
app.get('/api/doc', async (req, res) => {
  const relPath = String(req.query.path || '');
  if (!relPath) return res.status(400).json({ error: 'Missing path' });
  try {
    res.json(await store.getDoc(relPath));
  } catch (err) {
    if (err instanceof FileError) return res.status(err.status).json({ error: err.message });
    console.error('doc error:', err);
    res.status(500).json({ error: 'Failed to read document' });
  }
});

// GET /api/problem?path=<algorithm folder> -> { path, meta } (meta.json contents, e.g. { group }).
app.get('/api/problem', async (req, res) => {
  const relPath = String(req.query.path || '');
  if (!relPath) return res.status(400).json({ error: 'Missing path' });
  try {
    const meta = await store.getMeta(relPath);
    res.json({ path: relPath, meta });
  } catch (err) {
    if (err instanceof FileError) return res.status(err.status).json({ error: err.message });
    console.error('problem error:', err);
    res.status(500).json({ error: 'Failed to read problem metadata' });
  }
});

// POST /api/problem { parentPath, name, group?, ext } -> create a new problem folder.
app.post('/api/problem', async (req, res) => {
  const { parentPath, name, group, ext } = req.body || {};
  try {
    const result = await store.createProblem({ parentPath, name, group, ext });
    res.status(201).json(result);
  } catch (err) {
    if (err instanceof FileError) return res.status(err.status).json({ error: err.message });
    console.error('create problem error:', err);
    res.status(500).json({ error: 'Failed to create problem' });
  }
});

// POST /api/solution { problemPath, ext } -> add a language to an existing problem.
app.post('/api/solution', async (req, res) => {
  const { problemPath, ext } = req.body || {};
  try {
    const result = await store.createSolution({ problemPath, ext });
    res.status(201).json(result);
  } catch (err) {
    if (err instanceof FileError) return res.status(err.status).json({ error: err.message });
    console.error('create solution error:', err);
    res.status(500).json({ error: 'Failed to create solution' });
  }
});

// PUT /api/solution { path, content } -> overwrite an existing solution file (editable left pane).
app.put('/api/solution', async (req, res) => {
  const { path: filePath, content } = req.body || {};
  try {
    const result = await store.saveSolution({ path: filePath, content });
    res.json(result);
  } catch (err) {
    if (err instanceof FileError) return res.status(err.status).json({ error: err.message });
    console.error('save solution error:', err);
    res.status(500).json({ error: 'Failed to save solution' });
  }
});

// POST /api/solution/variant { problemPath, ext, variant, content } -> save playground as a named variant.
app.post('/api/solution/variant', async (req, res) => {
  const { problemPath, ext, variant, content } = req.body || {};
  try {
    const result = await store.saveVariantSolution({ problemPath, ext, variant, content });
    res.status(201).json(result);
  } catch (err) {
    if (err instanceof FileError) return res.status(err.status).json({ error: err.message });
    console.error('save variant error:', err);
    res.status(500).json({ error: 'Failed to save solution variant' });
  }
});

// POST /api/solution/playground { problemPath, ext, content } -> save playground as
// a language-typed solution (auto-named: solution.<ext> or next solution.v<N>.<ext>).
app.post('/api/solution/playground', async (req, res) => {
  const { problemPath, ext, content } = req.body || {};
  try {
    const result = await store.savePlaygroundSolution({ problemPath, ext, content });
    res.status(201).json(result);
  } catch (err) {
    if (err instanceof FileError) return res.status(err.status).json({ error: err.message });
    console.error('save playground error:', err);
    res.status(500).json({ error: 'Failed to save playground solution' });
  }
});

// GET /api/github/config -> { repo, branch, syncBranch, hasToken } (never returns the token).
app.get('/api/github/config', (_req, res) => {
  res.json(getGitHubConfig());
});

// POST /api/github/config { repo?, branch?, syncBranch?, token? } -> update GitHub sync config.
app.post('/api/github/config', (req, res) => {
  const { repo, branch, syncBranch, token } = req.body || {};
  res.json(setGitHubConfig({ repo, branch, syncBranch, token }));
});

// POST /api/sync -> commit store files missing from the repo, as one commit.
app.post('/api/sync', async (_req, res) => {
  try {
    const result = await syncToGitHub(store);
    res.json(result);
  } catch (err) {
    if (err instanceof FileError) return res.status(err.status).json({ error: err.message });
    console.error('sync error:', err);
    res.status(502).json({ error: 'Sync failed' });
  }
});

// POST /api/run { source, language, stdin } -> executes in the Piston sandbox.
app.post('/api/run', async (req, res) => {
  const { source, language, stdin } = req.body || {};

  if (typeof source !== 'string' || !source.trim()) {
    return res.status(400).json({ error: 'Missing source code' });
  }
  if (typeof language !== 'string' || !isSupportedLanguage(language)) {
    return res.status(400).json({ error: `Unsupported or missing language: ${language}` });
  }
  if (Buffer.byteLength(source, 'utf8') > MAX_SOURCE_BYTES) {
    return res.status(413).json({ error: 'Source code too large' });
  }
  if (stdin != null && Buffer.byteLength(String(stdin), 'utf8') > MAX_STDIN_BYTES) {
    return res.status(413).json({ error: 'Stdin too large' });
  }

  try {
    const result = await runInSandbox({
      source,
      languageKey: language,
      stdin: stdin != null ? String(stdin) : '',
    });
    res.json(result);
  } catch (err) {
    res.status(502).json({ ok: false, statusText: 'Execution error', error: err.message });
  }
});

// GET /api/ai/config -> { provider, model, available, authenticated, ... }.
app.get('/api/ai/config', async (_req, res) => {
  try {
    res.json(await getAIConfig());
  } catch (err) {
    console.error('ai config error:', err);
    res.status(500).json({ error: 'Failed to load AI config' });
  }
});

// POST /api/ai/login -> start GitHub Copilot device-flow sign-in.
// Returns { userCode, verificationUri } or { alreadySignedIn: true }.
app.post('/api/ai/login', async (_req, res) => {
  try {
    res.json(await startCopilotLogin());
  } catch (err) {
    if (err instanceof FileError) return res.status(err.status).json({ error: err.message });
    console.error('copilot login error:', err);
    res.status(502).json({ error: 'Copilot sign-in failed' });
  }
});

// GET /api/ai/status -> { authenticated, username? } for the Copilot provider.
app.get('/api/ai/status', async (_req, res) => {
  res.json(await getCopilotStatus());
});

// POST /api/ai/logout -> sign out of GitHub Copilot.
app.post('/api/ai/logout', async (_req, res) => {
  try {
    await copilotLogout();
    res.json({ ok: true });
  } catch (err) {
    console.error('copilot logout error:', err);
    res.status(502).json({ error: 'Copilot sign-out failed' });
  }
});

// POST /api/chat { messages:[{ role, content }] } -> { content, model }.
// Proxies to the GitHub Models API; the token stays server-side.
app.post('/api/chat', async (req, res) => {
  const { messages } = req.body || {};
  try {
    const result = await chatCompletion(messages);
    res.json(result);
  } catch (err) {
    if (err instanceof FileError) return res.status(err.status).json({ error: err.message });
    console.error('chat error:', err);
    res.status(502).json({ error: 'AI request failed' });
  }
});

// GET /api/study -> the persisted study entries array (cross-device).
app.get('/api/study', async (_req, res) => {
  try {
    // Progress changes constantly; never let a proxy or the browser cache it.
    res.set('Cache-Control', 'no-store');
    res.json(await studyStore.get());
  } catch (err) {
    console.error('study get error:', err);
    res.status(500).json({ error: 'Failed to load study data' });
  }
});

// PUT /api/study (body: array of entries) -> overwrite the study set.
app.put('/api/study', async (req, res) => {
  const entries = req.body;
  if (!Array.isArray(entries)) {
    return res.status(400).json({ error: 'Expected an array of study entries' });
  }
  if (entries.length > 5000) {
    return res.status(413).json({ error: 'Too many study entries' });
  }
  try {
    await studyStore.set(entries);
    res.json({ ok: true, count: entries.length });
  } catch (err) {
    console.error('study set error:', err);
    res.status(500).json({ error: 'Failed to save study data' });
  }
});

// Health probe for container orchestrators (Azure Container Apps ingress).
app.get('/healthz', (_req, res) => res.json({ ok: true }));

// Optionally serve the built frontend so a single container can host the whole app.
// Harmless in dev (Vite serves the UI on :5173); used for single-image deployments.
const distDir = path.resolve(__dirname, '..', 'dist');
if (fs.existsSync(distDir)) {
  app.use(express.static(distDir));
  app.get('*', (req, res, next) => {
    if (req.path.startsWith('/api/') || req.path === '/healthz') return next();
    res.sendFile(path.join(distDir, 'index.html'));
  });
}

app.listen(PORT, () => {
  console.log(`AlgoForge API listening on http://localhost:${PORT}`);
  console.log(`File source: ${process.env.FILE_SOURCE || 'disk'} · root: ${store.rootName()}`);
});
