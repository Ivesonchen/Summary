import { useEffect, useRef, useState } from 'react';
import { createMobiusView } from '../lib/mobiusCanvas';
import styles from './HomePage.module.css';

const initialView = () => new DOMMatrix().rotateSelf(0, 0, 2.6).rotateSelf(-66, 0, 0);

function attach(canvas: HTMLCanvasElement, ctx: CanvasRenderingContext2D) {
  const motion = window.matchMedia('(prefers-reduced-motion: reduce)');
  const controller = new AbortController();
  const { signal } = controller;
  let rotation = initialView();
  let drag: { id: number; x: number; y: number } | null = null;
  let view: ReturnType<typeof createMobiusView> | undefined;
  let request: number | undefined;
  let lastTime: number | undefined;
  let elapsed = 0;

  function schedule() {
    if (!document.hidden && request === undefined) request = requestAnimationFrame(draw);
  }

  function draw(now: number) {
    request = undefined;
    if (!view) {
      const ratio = Math.min(window.devicePixelRatio, 2);
      const width = Math.round(canvas.clientWidth * ratio);
      const height = Math.round(canvas.clientHeight * ratio);
      if (!width || !height) return;
      if (canvas.width !== width) canvas.width = width;
      if (canvas.height !== height) canvas.height = height;
      view = createMobiusView(ctx, rotation, ratio);
    }
    if (lastTime !== undefined && !motion.matches) elapsed += now - lastTime;
    lastTime = now;
    view(elapsed);
    if (!motion.matches) schedule();
  }

  function invalidate() {
    view = undefined;
    schedule();
  }

  function syncPlayback() {
    if (request !== undefined) cancelAnimationFrame(request);
    request = undefined;
    lastTime = undefined;
    schedule();
  }

  function rotate(dx: number, dy: number) {
    const degrees = Math.hypot(dx, dy);
    if (!degrees) return;
    // Rotate about the current screen axes, even after passing either pole.
    rotation.preMultiplySelf(new DOMMatrix().rotateAxisAngleSelf(dy, dx, 0, degrees));
    invalidate();
  }

  function reset() {
    rotation = initialView();
    invalidate();
  }

  canvas.addEventListener('pointerdown', (event) => {
    if (!event.isPrimary || event.button !== 0 || drag) return;
    canvas.setPointerCapture(event.pointerId);
    drag = { id: event.pointerId, x: event.clientX, y: event.clientY };
  }, { signal });
  canvas.addEventListener('pointermove', (event) => {
    if (drag?.id !== event.pointerId) return;
    const sensitivity = 240 / canvas.clientWidth;
    rotate((event.clientX - drag.x) * sensitivity, (event.clientY - drag.y) * sensitivity);
    drag.x = event.clientX;
    drag.y = event.clientY;
  }, { signal });
  function endDrag(event: PointerEvent) {
    if (drag?.id === event.pointerId) drag = null;
  }
  canvas.addEventListener('pointerup', endDrag, { signal });
  canvas.addEventListener('pointercancel', endDrag, { signal });
  canvas.addEventListener('lostpointercapture', endDrag, { signal });
  canvas.addEventListener('dblclick', reset, { signal });
  canvas.addEventListener('keydown', (event) => {
    if (event.ctrlKey || event.metaKey || event.altKey) return;
    switch (event.key) {
      case 'ArrowLeft': rotate(-15, 0); break;
      case 'ArrowRight': rotate(15, 0); break;
      case 'ArrowUp': rotate(0, -15); break;
      case 'ArrowDown': rotate(0, 15); break;
      case 'Home': reset(); break;
      default: return;
    }
    event.preventDefault();
  }, { signal });

  const observer = new ResizeObserver(invalidate);
  observer.observe(canvas);
  window.addEventListener('resize', invalidate, { signal });
  document.addEventListener('visibilitychange', syncPlayback, { signal });
  motion.addEventListener('change', syncPlayback, { signal });
  schedule();
  return () => {
    controller.abort();
    observer.disconnect();
    if (request !== undefined) cancelAnimationFrame(request);
  };
}

export default function MobiusStrip() {
  const canvas = useRef<HTMLCanvasElement>(null);
  const [unavailable, setUnavailable] = useState(false);
  useEffect(() => {
    const element = canvas.current;
    if (!element) return;
    const context = element.getContext('2d');
    if (!context) {
      setUnavailable(true);
      return;
    }
    return attach(element, context);
  }, []);

  if (unavailable) return <p role="status">The 3D view is unavailable in this browser.</p>;
  return (
    <canvas
      ref={canvas}
      className={styles.artwork}
      role="img"
      aria-label="A small ant on a wireframe Möbius strip. Drag or use arrow keys to rotate. Double-click or press Home to reset."
      aria-keyshortcuts="ArrowLeft ArrowRight ArrowUp ArrowDown Home"
      tabIndex={0}
    />
  );
}
