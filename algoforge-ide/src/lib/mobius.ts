export type Point = { x: number; y: number; z: number };
export type Wire = { a: Point; b: Point; kind: 'edge' | 'center' | 'grid'; outward: Point };
export type AntPart = { a: Point; b: Point; radius: number };

const turn = 2 * Math.PI;
const halfWidth = 0.32;
export const walkPeriodMs = 28_800;

// One turn reverses the across and up directions. Only the second turn
// returns the ant to its original orientation on the centerline.
function stripFrame(angle: number) {
  const phase = angle - 1.5 * Math.PI + 0.36;
  const twist = 0.405 + phase / 2 + 0.87 * Math.sin(phase);
  const wave = 2 * angle + 0.4;
  const c = Math.cos(angle);
  const s = Math.sin(angle);
  const cosTwist = Math.cos(twist);
  const sinTwist = Math.sin(twist);
  const height = -0.105 * Math.sin(wave);

  // Surface normal from the cross product of the width and centerline tangents.
  const slope = -0.21 * Math.cos(wave);
  const nx = cosTwist * s * slope - sinTwist * c;
  const ny = -cosTwist * c * slope - sinTwist * s;
  const length = Math.hypot(nx, ny, cosTwist);
  const normal = { x: nx / length, y: ny / length, z: cosTwist / length };
  function point(across: number, lift = 0): Point {
    const radius = 1 + across * cosTwist;
    return {
      x: radius * c + lift * normal.x,
      y: radius * s + lift * normal.y,
      z: height + across * sinTwist + lift * normal.z,
    };
  }
  return { point, normal };
}

export function stripPoint(angle: number, across = 0, lift = 0): Point {
  return stripFrame(angle).point(across, lift);
}

export function wireGrid(compact: boolean): Wire[] {
  const divisions = compact ? 10 : 14;
  const steps = compact ? 128 : 176;
  const wires: Wire[] = [];
  const row = (i: number) => {
    const { point } = stripFrame(turn * i / steps);
    return Array.from({ length: divisions + 1 }, (_, j) => point(halfWidth * (2 * j / divisions - 1)));
  };
  let start = row(0);
  for (let i = 0; i < steps; i++) {
    const end = row(i + 1);
    const angle = turn * (i + 0.5) / steps;
    const { normal } = stripFrame(angle);
    // The radial projection stays continuous when the normal reverses at the seam.
    const radial = normal.x * Math.cos(angle) + normal.y * Math.sin(angle);
    const outward = { x: radial * normal.x, y: radial * normal.y, z: radial * normal.z };
    for (const j of [0, divisions / 2, divisions]) {
      wires.push({ a: start[j], b: end[j], kind: j === divisions / 2 ? 'center' : 'edge', outward });
    }
    // Even row and column counts let the diamonds meet across the half-twist.
    for (let j = 0; j < divisions; j++) {
      const offset = (i + j) % 2;
      wires.push({ a: start[j + offset], b: end[j + 1 - offset], kind: 'grid', outward });
    }
    start = end;
  }
  return wires;
}

export function antPose(elapsedMs: number) {
  const cycle = (elapsedMs % walkPeriodMs) / walkPeriodMs;
  const angle = 2 * turn * (cycle + 0.625);
  const strides = 90;
  const phase = cycle * strides + 0.27;
  const height = 0.048 + 0.002 * Math.sin(2 * turn * phase);
  const at = (along: number, lift: number, across = 0) => stripPoint(angle + along, across, lift);
  const parts: AntPart[] = [];
  const segment = (a: Point, b: Point, radius: number) => parts.push({ a, b, radius });
  const thorax = at(0, height);
  const head = at(0.065, height + 0.004);
  const waist = at(-0.076, height);
  segment(waist, head, 0.0065);
  segment(at(-0.097, height + 0.005), waist, 0.033);
  segment(thorax, thorax, 0.021);
  segment(head, head, 0.027);

  for (const side of [-1, 1]) {
    for (const pair of [-1, 0, 1]) {
      // Front and rear legs alternate with the middle leg on the same side.
      const u = (phase + ((side > 0) !== (pair === 0) ? 0.5 : 0)) % 1;
      const stance = 0.55;
      const swing = Math.max(0, (u - stance) / (1 - stance));
      const travel = swing ** 2 * (3 - 2 * swing);
      const shift = 2 * turn / strides * (stance / 2 - u + travel);
      const lift = 0.022 * Math.sin(Math.PI * swing) ** 2;
      const foot = at(pair * 0.096 + shift, 0.005 + lift, side * (pair === 0 ? 0.115 : 0.095));
      const knee = at(pair * 0.045 + shift * 0.35, height + 0.012 + lift / 2, side * 0.065);
      segment(at(0.012 * pair, height, side * 0.01), knee, 0.0058);
      segment(knee, foot, 0.005);
    }
    const sweep = 0.009 * Math.sin(turn * cycle * 12 + side);
    const joint = at(0.108, height + 0.023, side * 0.052);
    const tip = at(0.147, height + 0.029 + sweep, side * 0.058 + sweep);
    segment(head, joint, 0.0048);
    segment(joint, tip, 0.0045);
    segment(tip, tip, 0.007);
  }
  return { parts, normal: stripFrame(angle).normal };
}
