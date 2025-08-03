import { Routes } from '@angular/router';

const routes: Routes = [
  {
    path: 'authority',
    data: { pageTitle: 'frontLiggeyApp.adminAuthority.home.title' },
    loadChildren: () => import('./admin/authority/authority.routes'),
  },
  {
    path: 'user-profile',
    data: { pageTitle: 'frontLiggeyApp.userProfile.home.title' },
    loadChildren: () => import('./user-profile/user-profile.routes'),
  },
  {
    path: 'offre',
    data: { pageTitle: 'frontLiggeyApp.offre.home.title' },
    loadChildren: () => import('./offre/offre.routes'),
  },
  {
    path: 'recruteur',
    data: { pageTitle: 'frontLiggeyApp.recruteur.home.title' },
    loadChildren: () => import('./recruteur/recruteur.routes'),
  },
  {
    path: 'candidat',
    data: { pageTitle: 'frontLiggeyApp.candidat.home.title' },
    loadChildren: () => import('./candidat/candidat.routes'),
  },
  {
    path: 'candidature',
    data: { pageTitle: 'frontLiggeyApp.candidature.home.title' },
    loadChildren: () => import('./candidature/candidature.routes'),
  },
  {
    path: 'experiences',
    data: { pageTitle: 'frontLiggeyApp.experiences.home.title' },
    loadChildren: () => import('./experiences/experiences.routes'),
  },
  {
    path: 'diplomes',
    data: { pageTitle: 'frontLiggeyApp.diplomes.home.title' },
    loadChildren: () => import('./diplomes/diplomes.routes'),
  },
  {
    path: 'competences',
    data: { pageTitle: 'frontLiggeyApp.competences.home.title' },
    loadChildren: () => import('./competences/competences.routes'),
  },
  {
    path: 'autres-ressources',
    data: { pageTitle: 'frontLiggeyApp.autresRessources.home.title' },
    loadChildren: () => import('./autres-ressources/autres-ressources.routes'),
  },
  /* jhipster-needle-add-entity-route - JHipster will add entity modules routes here */
];

export default routes;
