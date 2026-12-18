export const EDITOR_PATH = '/playground';
export const PRACTICE_PATH = '/go-practice';

export const destinations = [
  { page: 'practice', href: PRACTICE_PATH, label: 'Coding practice' },
  { page: 'english', href: '/eng-practice', label: 'English practice' },
  { page: 'design', href: '/design-practice', label: 'Design practice' },
] as const;

export type Destination = (typeof destinations)[number]['page'];
export type Route = 'home' | 'editor' | Destination;

export function routeAtPath(pathname: string): Route {
  const path = pathname.replace(/\/+$/, '');
  if (!path) return 'home';
  if (path === '/argo-practice') return 'practice';
  return destinations.find((item) => item.href === path)?.page ?? 'editor';
}
