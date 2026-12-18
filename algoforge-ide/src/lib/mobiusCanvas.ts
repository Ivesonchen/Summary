import { antPose, wireGrid, type Point, type Wire } from './mobius';

type Stroke = {
  depth: number;
  width: number;
  color: string;
};

type WireLayer = Stroke & { path: Path2D };
type BodyPart = Stroke & { a: Point; b: Point };
type RGB = readonly [number, number, number];

const strands = {
  edge: { width: 1.6, dark: [98, 121, 152], light: [246, 250, 255] },
  center: { width: 1.12, dark: [77, 106, 142], light: [200, 221, 244] },
  grid: { width: 0.75, dark: [57, 76, 100], light: [169, 185, 204] },
} satisfies Record<Wire['kind'], { width: number; dark: RGB; light: RGB }>;

function tint(dark: RGB, light: RGB, amount: number) {
  const mix = Math.max(0, Math.min(1, amount));
  const channels = dark.map((value, i) => Math.round(value + mix * (light[i] - value)));
  return `rgb(${channels.join(' ')})`;
}

function drawStroke(ctx: CanvasRenderingContext2D, line: WireLayer | BodyPart) {
  ctx.lineWidth = line.width;
  ctx.strokeStyle = line.color;
  if ('path' in line) {
    ctx.stroke(line.path);
    return;
  }
  const { a, b } = line;
  ctx.beginPath();
  if (a.x === b.x && a.y === b.y) {
    ctx.arc(a.x, a.y, line.width / 2, 0, 2 * Math.PI);
    ctx.fillStyle = line.color;
    ctx.fill();
  } else {
    ctx.moveTo(a.x, a.y);
    ctx.lineTo(b.x, b.y);
    ctx.stroke();
  }
}

export function createMobiusView(ctx: CanvasRenderingContext2D, rotation: DOMMatrixReadOnly, pixelRatio: number) {
  const { width, height } = ctx.canvas;
  const compact = width / pixelRatio < 480;
  const lineUnit = pixelRatio * (compact ? 0.88 : 1);
  const focalLength = 9;
  const project = (point: Point): Point => {
    const { x, y, z } = rotation.transformPoint(point);
    const zoom = focalLength / (focalLength - z);
    return { x: x * zoom, y: -y * zoom, z: z * zoom };
  };

  const facing = ({ x, y, z }: Point) => rotation.m13 * x + rotation.m23 * y + rotation.m33 * z;
  const grid = wireGrid(compact).map(({ a, b, kind, outward }) => ({
    a: project(a), b: project(b), kind, exposure: facing(outward),
  }));
  let scale = width * 0.355;
  for (const { a } of grid) {
    scale = Math.min(scale, width * 0.46 / Math.abs(a.x), height * 0.45 / Math.abs(a.y));
  }
  const screen = ({ x, y, z }: Point): Point => ({ x: width / 2 + x * scale, y: height / 2 + y * scale, z });

  // Batch nearby strands by depth. Replaying whole paths keeps antialiasing
  // stable and lets the ant pass between layers without filling any cells.
  const layers = new Map<string, WireLayer>();
  for (const { a, b, kind, exposure } of grid) {
    const depth = Math.round((a.z + b.z) * 16) / 32;
    const tone = Math.round((0.5 + 0.32 * depth + 0.23 * exposure) * 32) / 32;
    const key = `${kind}:${depth}:${tone}`;
    let layer = layers.get(key);
    if (!layer) {
      const strand = strands[kind];
      layer = {
        path: new Path2D(), depth,
        width: lineUnit * strand.width,
        color: tint(strand.dark, strand.light, tone),
      };
      layers.set(key, layer);
    }
    const start = screen(a);
    const end = screen(b);
    layer.path.moveTo(start.x, start.y);
    layer.path.lineTo(end.x, end.y);
  }
  const mesh = [...layers.values()].sort((a, b) => a.depth - b.depth);
  ctx.lineCap = 'round';

  return (elapsedMs: number) => {
    const { parts, normal } = antPose(elapsedMs);
    const side = facing(normal);
    const ant = parts.map((part): BodyPart => {
      const a = screen(project(part.a));
      const b = screen(project(part.b));
      const depth = (a.z + b.z) / 2 + part.radius;
      return {
        a, b, depth,
        width: Math.max(1.25 * lineUnit, 2 * scale * part.radius * (1 + depth / focalLength)),
        color: tint([112, 146, 186], [255, 255, 255], 0.5 + 0.14 * depth + 0.42 * side),
      };
    });
    const strokes: (WireLayer | BodyPart)[] = [...mesh];
    const outlineDepth = Math.min(...ant.map(({ depth }) => depth)) - 0.001;
    for (const part of ant) {
      strokes.push({ ...part, color: '#000', width: part.width + 2 * pixelRatio, depth: outlineDepth }, part);
    }
    strokes.sort((a, b) => a.depth - b.depth);
    ctx.clearRect(0, 0, width, height);
    for (const stroke of strokes) drawStroke(ctx, stroke);
  };
}
