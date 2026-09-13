import fs from 'node:fs';
import path from 'node:path';

const root = path.resolve(process.argv[2] || './Hack2hire');
const walk = (d) => fs.readdirSync(d, { withFileTypes: true }).flatMap((e) => {
  const p = path.join(d, e.name);
  return e.isDirectory() ? walk(p) : [p];
});

const files = walk(root);
const qDirs = [...new Set(files.map((f) => path.dirname(f)))];

const unresolved = [];
const tiny = [];
const noTests = [];
const noDesc = [];
const noSolution = [];

for (const d of qDirs) {
  const readme = path.join(d, 'README.md');
  if (!fs.existsSync(readme)) continue;
  const md = fs.readFileSync(readme, 'utf8');
  const rel = path.relative(root, d);
  if (!md.includes('## Problem')) noDesc.push(rel);
  if (!md.includes('## Test cases')) noTests.push(rel);
  if (/(^|\n)\$[0-9a-f]{1,3}(\n|$)/.test(md)) unresolved.push(rel + ' (README)');

  const sol = path.join(d, 'solution.java');
  if (!fs.existsSync(sol)) { noSolution.push(rel); continue; }
  const c = fs.readFileSync(sol, 'utf8');
  if (/^\$[0-9a-f]{1,3}\s*$/.test(c)) unresolved.push(rel + '/solution.java');
  else if (c.trim().length < 60) tiny.push(rel + '/solution.java (' + c.trim().length + 'b)');
}

console.log('question folders      :', qDirs.filter((d) => fs.existsSync(path.join(d, 'README.md'))).length);
console.log('unresolved $refs      :', unresolved.length, unresolved.slice(0, 8));
console.log('tiny solution files   :', tiny.length, tiny.slice(0, 8));
console.log('missing ## Problem    :', noDesc.length, noDesc.slice(0, 8));
console.log('missing solution.java :', noSolution.length, noSolution.slice(0, 8));
console.log('no test cases         :', noTests.length, noTests.slice(0, 8));
