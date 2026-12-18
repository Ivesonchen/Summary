import assert from 'node:assert/strict';
import test from 'node:test';
import { antPose, stripPoint, walkPeriodMs, wireGrid } from '../src/lib/mobius.ts';

const distance = (a, b) => Math.hypot(a.x - b.x, a.y - b.y, a.z - b.z);
const midpoint = (a, b) => ({ x: (a.x + b.x) / 2, y: (a.y + b.y) / 2, z: (a.z + b.z) / 2 });

function assertSingleLoop(wires) {
  const first = wires.pop();
  assert.ok(first);
  let end = first.b;
  while (wires.length) {
    const next = wires.findIndex(({ a }) => distance(a, end) < 1e-8);
    assert.notEqual(next, -1, 'The wire must continue across the seam');
    end = wires.splice(next, 1)[0].b;
  }
  assert.ok(distance(first.a, end) < 1e-8);
}

for (const compact of [false, true]) {
  test(`the ${compact ? 'phone' : 'desktop'} mesh has one boundary and one closed centerline`, () => {
    const wires = wireGrid(compact);
    const edges = wires.filter((w) => w.kind === 'edge');
    const center = wires.filter((w) => w.kind === 'center');
    for (const { a } of center) {
      const sides = edges.filter((edge) => Math.abs(distance(edge.a, a) - 0.32) < 1e-8);
      assert.equal(sides.length, 2);
      assert.ok(distance(midpoint(sides[0].a, sides[1].a), a) < 1e-8);
    }
    assertSingleLoop(edges);
    assertSingleLoop(center);
  });

  test(`the ${compact ? 'phone' : 'desktop'} diamond weave has no loose ends at the twist`, () => {
    const mesh = wireGrid(compact).filter((w) => w.kind === 'grid');
    const key = (p) => [p.x, p.y, p.z].map((n) => Math.round(n * 1e7)).join(',');
    const joints = new Map();
    for (const { a, b } of mesh) {
      const from = stripPoint(Math.atan2(a.y, a.x));
      const to = stripPoint(Math.atan2(b.y, b.x));
      assert.ok(distance(from, to) > 1e-8, 'Each strand must advance around the strip');
      assert.ok(Math.abs(distance(a, from) - distance(b, to)) > 1e-8, 'Each strand must also cross the strip');
      joints.set(key(a), (joints.get(key(a)) ?? 0) + 1);
      joints.set(key(b), (joints.get(key(b)) ?? 0) - 1);
    }
    assert.ok(joints.size > 0);
    assert.ok([...joints.values()].every((balance) => balance === 0));
  });
}

test('the ant travels along the middle, flips after one lap and returns after two', () => {
  const lap = walkPeriodMs / 2;
  const positions = new Set();
  for (let i = 0; i < 72; i++) {
    const time = lap * i / 72;
    const body = antPose(time);
    const otherSide = antPose(time + lap);
    assert.ok(Math.abs(Math.hypot(body.normal.x, body.normal.y, body.normal.z) - 1) < 1e-8);
    assert.ok(distance(midpoint(body.normal, otherSide.normal), { x: 0, y: 0, z: 0 }) < 1e-8);
    const points = body.parts.flatMap(({ a, b }) => [a, b]);
    const reverse = otherSide.parts.flatMap(({ a, b }) => [a, b]);
    const mean = (key) => points.reduce((sum, p) => sum + p[key], 0) / points.length;
    const angle = Math.atan2(mean('y'), mean('x'));
    const center = stripPoint(angle);
    positions.add(Math.floor((angle + Math.PI) * 4 / Math.PI));
    assert.ok(distance(center, { x: mean('x'), y: mean('y'), z: mean('z') }) < 0.08);
    for (const [j, point] of points.entries()) {
      const axis = midpoint(point, reverse[j]);
      assert.ok(distance(axis, stripPoint(Math.atan2(axis.y, axis.x))) < 1e-8);
    }
  }
  assert.equal(positions.size, 8);
  assert.notDeepEqual(antPose(0), antPose(lap));
  assert.deepEqual(antPose(0), antPose(walkPeriodMs));
});
