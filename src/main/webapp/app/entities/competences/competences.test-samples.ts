import { ICompetences, NewCompetences } from './competences.model';

export const sampleWithRequiredData: ICompetences = {
  id: 16564,
};

export const sampleWithPartialData: ICompetences = {
  id: 546,
};

export const sampleWithFullData: ICompetences = {
  id: 5527,
  nomCompetence: "d'après de façon à ce que",
};

export const sampleWithNewData: NewCompetences = {
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
