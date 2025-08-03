import { Routes } from '@angular/router';

import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';
import { ASC } from 'app/config/navigation.constants';
import DiplomesResolve from './route/diplomes-routing-resolve.service';

const diplomesRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/diplomes.component').then(m => m.DiplomesComponent),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/diplomes-detail.component').then(m => m.DiplomesDetailComponent),
    resolve: {
      diplomes: DiplomesResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/diplomes-update.component').then(m => m.DiplomesUpdateComponent),
    resolve: {
      diplomes: DiplomesResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/diplomes-update.component').then(m => m.DiplomesUpdateComponent),
    resolve: {
      diplomes: DiplomesResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default diplomesRoute;
