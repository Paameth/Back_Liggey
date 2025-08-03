import { Routes } from '@angular/router';

import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';
import { ASC } from 'app/config/navigation.constants';
import ExperiencesResolve from './route/experiences-routing-resolve.service';

const experiencesRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/experiences.component').then(m => m.ExperiencesComponent),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/experiences-detail.component').then(m => m.ExperiencesDetailComponent),
    resolve: {
      experiences: ExperiencesResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/experiences-update.component').then(m => m.ExperiencesUpdateComponent),
    resolve: {
      experiences: ExperiencesResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/experiences-update.component').then(m => m.ExperiencesUpdateComponent),
    resolve: {
      experiences: ExperiencesResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default experiencesRoute;
