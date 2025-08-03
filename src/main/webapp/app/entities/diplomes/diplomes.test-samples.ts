import dayjs from 'dayjs/esm';

import { IDiplomes, NewDiplomes } from './diplomes.model';

export const sampleWithRequiredData: IDiplomes = {
  id: 29850,
};

export const sampleWithPartialData: IDiplomes = {
  id: 4556,
  intituleDiplome: 'promouvoir prestataire de services hormis',
  niveau: 'montrer',
  dateDebut: dayjs('2025-08-03T17:32'),
  dateFin: dayjs('2025-08-03T16:12'),
};

export const sampleWithFullData: IDiplomes = {
  id: 22669,
  intituleDiplome: 'vlan',
  niveau: 'rose vider oui',
  etablissement: 'gigantesque',
  dateDebut: dayjs('2025-08-03T07:11'),
  dateFin: dayjs('2025-08-03T17:54'),
};

export const sampleWithNewData: NewDiplomes = {
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
