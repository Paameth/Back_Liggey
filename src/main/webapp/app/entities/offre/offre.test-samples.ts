import dayjs from 'dayjs/esm';

import { IOffre, NewOffre } from './offre.model';

export const sampleWithRequiredData: IOffre = {
  id: 11043,
  intitule: 'vouh verger abandonner',
  description: 'auprès de grandement quoique',
  typeContrat: 'STAGE',
  poste: 'ouah cocorico',
  localisation: 'compléter',
  remuneration: 25938,
  datePublication: dayjs('2025-08-03T16:28'),
  statut: true,
};

export const sampleWithPartialData: IOffre = {
  id: 11516,
  intitule: 'fendre gens alors',
  description: 'gratis mairie',
  typeContrat: 'CDI',
  poste: 'oups tantôt paf',
  localisation: 'appliquer',
  remuneration: 27013,
  datePublication: dayjs('2025-08-03T02:08'),
  statut: false,
};

export const sampleWithFullData: IOffre = {
  id: 14500,
  intitule: 'raser vu que bzzz',
  description: 'spécialiste hebdomadaire',
  typeContrat: 'CDD',
  poste: 'drelin',
  photo: 'fidèle membre du personnel touchant',
  localisation: 'passablement fonctionnaire',
  remuneration: 19507,
  datePublication: dayjs('2025-08-03T10:10'),
  dateExpiration: dayjs('2025-08-03T08:30'),
  nombrePostes: 28781,
  statut: true,
};

export const sampleWithNewData: NewOffre = {
  intitule: 'tellement',
  description: 'sous',
  typeContrat: 'CDD',
  poste: 'broum en faveur de trier',
  localisation: 'premièrement euh céder',
  remuneration: 15325,
  datePublication: dayjs('2025-08-03T16:48'),
  statut: false,
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
