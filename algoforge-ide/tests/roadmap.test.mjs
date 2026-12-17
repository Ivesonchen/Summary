import assert from 'node:assert/strict';
import { resolve } from 'node:path';
import test from 'node:test';
import { createFileStore } from '../server/fileStore.mjs';
import {
  ROADMAP_DOC,
  indexProblems,
  parseRoadmap,
  resolveDocLink,
  resolveProblemLink,
  roadmapProgress,
} from '../src/lib/roadmap.ts';

const path = 'Practice/Pairs/Two (II)';
const href = '../Practice/Pairs/Two%20%28II%29';
const variant = { ext: 'py', variant: 'fast', path: `${path}/solution.fast.py` };
const problem = {
  type: 'problem',
  name: 'Two Sum (II)',
  path,
  languages: [{ ext: 'md', path: `${path}/solution.md` }, variant],
};
const index = indexProblems([{
  name: 'Practice',
  children: [
    { type: 'folder', name: 'Pairs', path: 'Practice/Pairs', children: [problem] },
    { type: 'file', path: 'Practice/loose.py' },
  ],
}]);

test('document links decode segments without losing malformed escapes or keeping queries and fragments', () => {
  assert.equal(resolveDocLink(ROADMAP_DOC, `${href}/./solution.md?view=1#code`), `${path}/solution.md`);
  assert.equal(resolveDocLink('a/b/c.md', '../bad%ZZ/a%23b#here'), 'a/bad%ZZ/a#b');
});

test('folders and migrated Java links select the default, exact files select their variant', () => {
  assert.deepEqual([...index.keys()], [path]);
  assert.deepEqual(resolveProblemLink(index, path), { problem });
  assert.deepEqual(resolveProblemLink(index, `${path}/solution.java`), { problem });
  assert.deepEqual(resolveProblemLink(index, variant.path), { problem, language: variant });
  assert.equal(resolveProblemLink(index, 'Practice/Pairs/Removed/solution.java'), null);
  assert.equal(resolveProblemLink(index, `${path}/README.md`), null);
});

test('a chapter keeps the first link per folder, its topic and the full tree title', () => {
  const sections = parseRoadmap(`
## 2. Pairs —— 数对
**Signals 信号:** sorted \`a[i]\`. **Core techniques 核心套路:** two *pointers*.

### 2.1 Sorted
- [II](${href}/solution.fast.py?x#answer)
- [again](${href}/)

### 2.2 Unsorted
[same](${href}/solution.md) · [Missing](../Practice/Missing/solution.js)

## Maps
[shared](${href}/solution.java)
`, index);
  assert.deepEqual(sections, [
    {
      title: 'Pairs', translation: '数对', signals: 'sorted a[i].', techniques: 'two pointers.',
      problems: [
        { path, title: problem.name, topic: '2.1 Sorted', target: { problem, language: variant } },
        { path: 'Practice/Missing', title: 'Missing', topic: '2.2 Unsorted', target: null },
      ],
    },
    {
      title: 'Maps', translation: '', signals: '', techniques: '',
      problems: [{ path, title: problem.name, topic: null, target: { problem } }],
    },
  ]);
});

test('reference chapters, external links, categories and code are not practice problems', () => {
  assert.deepEqual(parseRoadmap(`
[before a chapter](${href})

## Resources
[category](../Practice/Pairs) [note](./Other.md) [readme](${href}/README.md)
[external](https://example.org/a/solution.md) [external](//example.org/b/solution.java)
[anchor](#section) [email](mailto:foo/solution.md) ![image](${href}/solution.md)
\`[example](${href}/solution.md)\`

~~~
## Fake heading
[example](${href}/solution.md)
~~~
`, index), []);
});

test('Study ratings count once across chapters and unrelated entries do not count', () => {
  const chapters = parseRoadmap(`## A
[folder](${href}/) [new](../Practice/New/solution.md)
## B
[file](${href}/solution.md)`, index);
  const done = new Set([path, 'Other/Unrelated']);
  assert.deepEqual(roadmapProgress(chapters, done), { completed: 1, total: 2 });
  assert.deepEqual(roadmapProgress([chapters[1]], done), { completed: 1, total: 1 });
  assert.deepEqual(roadmapProgress([], done), { completed: 0, total: 0 });
});

test('the disk tree resolves the checked-in roadmap in source order', async (t) => {
  process.env.FILE_SOURCE = 'disk';
  process.env.LOCAL_REPO_ROOT = resolve(import.meta.dirname, '../..');
  const store = await createFileStore();
  const { content } = await store.getDoc(ROADMAP_DOC);
  const tree = indexProblems((await store.getTree()).sections);
  const chapters = parseRoadmap(content, tree);
  const problems = chapters.flatMap((chapter) => chapter.problems);
  const links = content.matchAll(/\]\(\.\.\/([^)]+\/solution\.[^)]+)\)/g);
  const files = Array.from(links, ([, file]) => decodeURIComponent(file));
  assert.deepEqual(problems.map((item) => item.target?.language?.path), files);
  assert.ok(chapters.every((item) => item.translation && item.signals && item.techniques));
  assert.equal(chapters[0].title, 'Arrays & Two Pointers');
  assert.equal(chapters[0].translation, '数组与双指针');
  const binarySearch = chapters.find((item) => item.title === 'Binary Search');
  assert.ok(binarySearch.techniques.includes('left + (right - left) / 2'));
  const dp = chapters.find((item) => item.title === 'Dynamic Programming');
  assert.equal(dp.problems.find((item) => item.title === 'House Robber II').topic, '15.1 1-D linear 一维线性');
  const { total } = roadmapProgress(chapters, new Set());
  t.diagnostic(`${tree.size} indexed problems, ${chapters.length} chapters, ${problems.length} links, ${total} folders`);

  await t.test('each exercise opens a Chinese explanation and pseudocode before the Java solution', async () => {
    for (const file of new Set(files)) {
      assert.ok(file.endsWith('/solution.md'), file);
      const lesson = await store.getFile(file);
      assert.equal(lesson.codeExt, 'java', file);
      const text = lesson.content.replace(/\r\n/g, '\n');
      const algorithm = text.indexOf('\n## 推荐算法\n');
      const steps = text.indexOf('\n## 伪代码\n');
      const java = text.indexOf('\n## Solution\n');
      assert.ok(algorithm >= 0 && algorithm < steps && steps < java, file);
      assert.match(text.slice(algorithm, steps), /时间[\s\S]*空间/, file);
      const pseudocode = text.slice(steps, java).match(/```text\n([\s\S]*?)\n```/);
      assert.ok(pseudocode && /\p{Script=Han}/u.test(pseudocode[1]), file);
      assert.ok(pseudocode[1].split('\n').filter((line) => line.trim()).length >= 3, file);
    }
  });
});
