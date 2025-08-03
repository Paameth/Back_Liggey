import { Routes } from '@angular/router';

import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';
import { ASC } from 'app/config/navigation.constants';
import AutresRessourcesResolve from './route/autres-ressources-routing-resolve.service';

const autresRessourcesRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/autres-ressources.component').then(m => m.AutresRessourcesComponent),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/autres-ressources-detail.component').then(m => m.AutresRessourcesDetailComponent),
    resolve: {
      autresRessources: AutresRessourcesResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/autres-ressources-update.component').then(m => m.AutresRessourcesUpdateComponent),
    resolve: {
      autresRessources: AutresRessourcesResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/autres-ressources-update.component').then(m => m.AutresRessourcesUpdateComponent),
    resolve: {
      autresRessources: AutresRessourcesResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default autresRessourcesRoute;
