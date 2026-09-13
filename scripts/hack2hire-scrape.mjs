// Scrapes Hack2hire question bank into local markdown + Java files.
// Auth comes from a Playwright storageState file (never hard-coded here).
//
// Each question is written as:
//   <NNN - Title>/README.md      problem description, signature, test cases
//   <NNN - Title>/solution.java  official Java solution
//
// Usage:
//   node scripts/hack2hire-scrape.mjs --companies UBER
//   node scripts/hack2hire-scrape.mjs --all
//   node scripts/hack2hire-scrape.mjs --companies UBER,AIRBNB --out ./Hack2hire

import fs from 'node:fs/promises';
import path from 'node:path';

const STATE = process.env.H2H_STATE || 'C:\\Users\\iveso\\AppData\\Local\\Temp\\h2h-state.json';
const SITE = 'https://www.hack2hire.com';
const API = 'https://api.hack2hire.com/algro/v1';

const args = process.argv.slice(2);
const getArg = (n, d) => {
  const i = args.indexOf(n);
  return i >= 0 && args[i + 1] ? args[i + 1] : d;
};
const OUT = path.resolve(getArg('--out', path.join(process.cwd(), 'Hack2hire')));
const ONLY = getArg('--companies', '');
const ALL = args.includes('--all');
const DELAY = Number(getArg('--delay', '600'));

const sleep = (ms) => new Promise((r) => setTimeout(r, ms));

// ---------- auth ----------
let COOKIE = '';
async function loadCookies() {
  const raw = JSON.parse(await fs.readFile(STATE, 'utf8'));
  COOKIE = raw.cookies
    .filter((c) => (c.domain || '').includes('hack2hire.com'))
    .map((c) => `${c.name}=${c.value}`)
    .join('; ');
  if (!COOKIE) throw new Error('No hack2hire cookies found in ' + STATE);
}

async function get(url, asJson = false) {
  const res = await fetch(url, {
    headers: {
      cookie: COOKIE,
      'user-agent': 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 Chrome/151 Safari/537.36',
      accept: asJson ? 'application/json' : 'text/html,application/xhtml+xml',
    },
  });
  if (!res.ok) throw new Error(`${res.status} ${url}`);
  return asJson ? res.json() : res.text();
}

// ---------- React Server Component flight parsing ----------
function extractFlight(html) {
  const re = /self\.__next_f\.push\(\[1,("(?:[^"\\]|\\.)*")\]\)/g;
  let m;
  let out = '';
  while ((m = re.exec(html))) {
    try {
      out += JSON.parse(m[1]);
    } catch {
      /* skip malformed chunk */
    }
  }
  return out;
}

// Rows look like `1a:T70e,<text>` (length in hex BYTES) or `9:<json>`.
// Parsing is sequential because a text row is NOT always newline-terminated:
// the next header can begin immediately after the counted bytes. If a header
// fails to parse we resync to the next `\n<hex>:` rather than aborting.
function parseRows(flight) {
  const rows = {};
  const enc = new TextEncoder();
  const dec = new TextDecoder();
  const resync = (from) => {
    const m = /\n([0-9a-fA-F]{1,4}):/.exec(flight.slice(from));
    return m ? from + m.index + 1 : -1;
  };

  let pos = 0;
  while (pos < flight.length) {
    const hm = /^([0-9a-fA-F]{1,4}):/.exec(flight.slice(pos, pos + 8));
    if (!hm) {
      const next = resync(pos);
      if (next < 0) break;
      pos = next;
      continue;
    }
    const id = hm[1];
    const payload = pos + hm[0].length;
    const tm = /^T([0-9a-fA-F]+),/.exec(flight.slice(payload, payload + 12));
    if (tm) {
      const byteLen = parseInt(tm[1], 16);
      const start = payload + tm[0].length;
      const text = dec.decode(enc.encode(flight.slice(start)).slice(0, byteLen));
      rows[id] = { text: true, value: text };
      pos = start + text.length;
      if (flight[pos] === '\n') pos++;
    } else {
      const nl = flight.indexOf('\n', payload);
      rows[id] = { text: false, value: nl < 0 ? flight.slice(payload) : flight.slice(payload, nl) };
      pos = nl < 0 ? flight.length : nl + 1;
    }
  }
  return rows;
}

// Pull a balanced JSON object that follows `"key":`
function sliceObjectAfter(str, key) {
  const k = `"${key}":`;
  const i = str.indexOf(k);
  if (i < 0) return null;
  let start = str.indexOf('{', i);
  if (start < 0) return null;
  let depth = 0;
  let inStr = false;
  let esc = false;
  for (let j = start; j < str.length; j++) {
    const c = str[j];
    if (esc) { esc = false; continue; }
    if (c === '\\') { esc = true; continue; }
    if (c === '"') { inStr = !inStr; continue; }
    if (inStr) continue;
    if (c === '{') depth++;
    else if (c === '}') {
      depth--;
      if (depth === 0) return str.slice(start, j + 1);
    }
  }
  return null;
}

// Replace RSC placeholders ("$18", "$undefined", "$$literal") with real values.
function resolveRefs(node, rows, seen = 0) {
  if (seen > 50) return node;
  if (typeof node === 'string') {
    if (node === '$undefined') return undefined;
    if (node.startsWith('$$')) return node.slice(1);
    const m = /^\$L?([0-9a-fA-F]+)$/.exec(node);
    if (m && rows[m[1]] !== undefined) {
      const row = rows[m[1]];
      if (row.text) return row.value; // plain text chunk, keep verbatim
      try { return resolveRefs(JSON.parse(row.value), rows, seen + 1); } catch { return row.value; }
    }
    return node;
  }
  if (Array.isArray(node)) return node.map((n) => resolveRefs(n, rows, seen + 1));
  if (node && typeof node === 'object') {
    const o = {};
    for (const [k, v] of Object.entries(node)) {
      const r = resolveRefs(v, rows, seen + 1);
      if (r !== undefined) o[k] = r;
    }
    return o;
  }
  return node;
}

// ---------- API ----------
async function listCompanies() {
  const j = await get(`${API}/post/company-statistics`, true);
  const rows = j.data?.data || [];
  return rows
    .filter((r) => (r.postTypeRecords || []).some((p) => p.postType === 'ALGORITHM' && p.postCount > 0))
    .map((r) => r.company);
}

async function listQuestions(company) {
  const url = `${API}/post/filter?perPage=500&page=1&companyTags=${encodeURIComponent(company)}&type=ALGORITHM&sortBy=isLocked`;
  const j = await get(url, true);
  return j.data?.data || [];
}

async function fetchDetail(companySlug, postId, questionId) {
  const url = `${SITE}/question-bank/companies/${companySlug}/coding-questions/${postId}/practice?questionId=${questionId}`;
  const html = await get(url);
  const flight = extractFlight(html);
  const rows = parseRows(flight);
  const objStr = sliceObjectAfter(flight, 'codingQuestionSsrResponse');
  if (!objStr) return null;
  let parsed;
  try { parsed = JSON.parse(objStr); } catch { return null; }
  return resolveRefs(parsed?.data ?? parsed, rows);
}

// ---------- output ----------
const DIFF = { 1: 'EASY', 2: 'MEDIUM', 3: 'HARD' };

const clean = (s) =>
  String(s || '')
    .replace(/<!--\s*#*PREMIUM_CONTENT_DELIMITER#*\s*-->/g, '')
    .replace(/\n{3,}/g, '\n\n')
    .trim();

const safe = (s) =>
  String(s)
    .replace(/[<>:"/\\|?*\u0000-\u001f]/g, '')
    .replace(/\s+/g, ' ')
    .trim()
    .replace(/\.+$/, '')
    .slice(0, 90);

// Render a stored test-case value back into readable literal form.
function lit(v) {
  if (v === null) return 'null';
  if (typeof v === 'string') return JSON.stringify(v);
  if (Array.isArray(v)) return '[' + v.map(lit).join(', ') + ']';
  if (typeof v === 'object') return JSON.stringify(v);
  return String(v);
}

function renderTests(testCases, def) {
  if (!testCases?.length) return [];
  // Param names come from the method definitions; constructors are unnamed
  // upstream, so their args fall back to arg0/arg1.
  const names = (def?.methods || []).reduce((acc, m) => {
    acc[m.name] = (m.params || []).map((p) => p.name);
    return acc;
  }, {});

  const L = ['## Test cases', ''];
  testCases.forEach((tc, i) => {
    const steps = tc.steps || [];
    L.push(`**Case ${i + 1}**`, '', '```');
    for (const s of steps) {
      const ps = names[s.methodName] || [];
      if (steps.length > 1) L.push(`# ${s.methodName}`);
      (s.input || []).forEach((v, j) => L.push(`Input:    ${ps[j] || 'arg' + j} = ${lit(v)}`));
      L.push('Expected: ' + lit(s.expected));
    }
    L.push('```', '');
  });
  return L;
}

function toMarkdown(post, detail, company) {
  const L = [];
  L.push(`# ${post.title}`, '');

  const tags = (post.algorithmTags || []).join(', ');
  L.push('| Field | Value |', '| --- | --- |');
  L.push(`| Company | ${company} |`);
  L.push(`| Difficulty | ${DIFF[post.difficulty] || post.difficulty || '?'} |`);
  if (tags) L.push(`| Topics | ${tags} |`);
  if (post.stages?.length) L.push(`| Interview stage | ${post.stages.join(', ')} |`);
  if (post.frequency != null) L.push(`| Frequency | ${post.frequency} |`);
  L.push(`| Source | ${SITE}/question-bank/companies/${post._slug}/coding-questions/${post.id}/practice?questionId=${detail?.id} |`);
  L.push('');

  if (detail?.description) L.push('## Problem', '', clean(detail.description), '');

  const def = detail?.definition;
  if (def?.methods?.length) {
    L.push('## Signature', '', '```java');
    for (const m of def.methods) {
      const ps = (m.params || []).map((p) => `${p.type} ${p.name}`).join(', ');
      L.push(`public ${m.returnType} ${m.name}(${ps})`);
    }
    L.push('```', '');
  }

  L.push(...renderTests(detail?.testCases, def));
  return L.join('\n').replace(/\n{3,}/g, '\n\n').trimEnd() + '\n';
}

async function writeQuestion(dir, post, detail, company) {
  await fs.mkdir(dir, { recursive: true });
  await fs.writeFile(path.join(dir, 'README.md'), toMarkdown(post, detail, company), 'utf8');

  // Official Java solution, falling back to the empty stub when absent.
  const java = detail?.language?.java;
  const code = java?.solutionCode || java?.predefinedCode;
  if (code) await fs.writeFile(path.join(dir, 'solution.java'), code.trimEnd() + '\n', 'utf8');
  return Boolean(java?.solutionCode);
}

// ---------- main ----------
async function main() {
  await loadCookies();

  let companies;
  if (ONLY) companies = ONLY.split(',').map((s) => s.trim().toUpperCase()).filter(Boolean);
  else if (ALL) companies = await listCompanies();
  else {
    console.error('Specify --companies UBER,AIRBNB or --all');
    process.exit(1);
  }

  console.log(`Output: ${OUT}`);
  console.log(`Companies (${companies.length}): ${companies.join(', ')}\n`);

  const summary = [];
  for (const company of companies) {
    // Site slugs keep underscores (e.g. CAPITAL_ONE -> capital_one).
    const slug = company.toLowerCase();
    let posts;
    try {
      posts = await listQuestions(company);
    } catch (e) {
      console.error(`  ! ${company}: list failed - ${e.message}`);
      continue;
    }
    const label = company.charAt(0) + company.slice(1).toLowerCase();
    const cDir = path.join(OUT, safe(label.replace(/_/g, ' ')));
    console.log(`${company}: ${posts.length} coding questions`);

    let ok = 0;
    let fail = 0;
    for (let i = 0; i < posts.length; i++) {
      const post = posts[i];
      post._slug = slug;
      const qid = post.codingQuestions?.[0]?.id;
      const n = String(i + 1).padStart(3, '0');
      const dir = path.join(cDir, `${n} - ${safe(post.title)}`);

      if (!qid) {
        console.log(`  [${n}] ${post.title} - no coding question, skipped`);
        continue;
      }
      try {
        const detail = await fetchDetail(slug, post.id, qid);
        if (!detail || !detail.description) {
          fail++;
          console.log(`  [${n}] ${post.title} - LOCKED / no content`);
        } else {
          ok++;
          const hasSol = await writeQuestion(dir, post, detail, label);
          const nTc = (detail.testCases || []).length;
          console.log(`  [${n}] ${post.title} - ok (${nTc} tests${hasSol ? '' : ', stub only'})`);
        }
      } catch (e) {
        fail++;
        console.log(`  [${n}] ${post.title} - ERROR ${e.message}`);
      }
      await sleep(DELAY);
    }
    summary.push({ company, total: posts.length, ok, fail });
    console.log('');
  }

  console.log('=== Summary ===');
  for (const s of summary) console.log(`${s.company}: ${s.ok} saved, ${s.fail} failed/locked, ${s.total} total`);
}

main().catch((e) => {
  console.error(e);
  process.exit(1);
});
