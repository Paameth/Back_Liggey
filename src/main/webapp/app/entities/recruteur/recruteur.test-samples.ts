import { IRecruteur, NewRecruteur } from './recruteur.model';

export const sampleWithRequiredData: IRecruteur = {
  id: 7612,
  nomEntreprise: 'responsable',
  secteurEntreprise: 'raide pendant que groin groin',
};

export const sampleWithPartialData: IRecruteur = {
  id: 31099,
  nomEntreprise: 'toc ici',
  secteurEntreprise: 'toujours',
};

export const sampleWithFullData: IRecruteur = {
  id: 22999,
  nomEntreprise: 'à partir de calmer',
  secteurEntreprise: 'du moment que puis',
};

export const sampleWithNewData: NewRecruteur = {
  nomEntreprise: 'blablabla',
  secteurEntreprise: 'y',
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
