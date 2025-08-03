import { Routes } from '@angular/router';

import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';
import { ASC } from 'app/config/navigation.constants';
import CompetencesResolve from './route/competences-routing-resolve.service';

const competencesRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/competences.component').then(m => m.CompetencesComponent),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/competences-detail.component').then(m => m.CompetencesDetailComponent),
    resolve: {
      competences: CompetencesResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/competences-update.component').then(m => m.CompetencesUpdateComponent),
    resolve: {
      competences: CompetencesResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/competences-update.component').then(m => m.CompetencesUpdateComponent),
    resolve: {
      competences: CompetencesResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default competencesRoute;
