import { Routes } from '@angular/router';

// Every page is lazy-loaded (ADR 0003). The shared shell and real pages come
// with roadmap R-03 and later packages; until then every path shows the placeholder.
export const routes: Routes = [
  {
    path: '**',
    loadComponent: () => import('./pages/placeholder/placeholder').then((m) => m.Placeholder),
  },
];
