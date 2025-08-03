import { IExperiences, NewExperiences } from './experiences.model';

export const sampleWithRequiredData: IExperiences = {
  id: 26105,
  poste: 'athlète',
  ville: 'au défaut de',
  entreprise: 'chef membre de l’équipe avant de',
};

export const sampleWithPartialData: IExperiences = {
  id: 15361,
  poste: 'mélancolique exclure gai',
  ville: 'antagoniste membre à vie à bas de',
  entreprise: 'de la part de du fait que douter',
};

export const sampleWithFullData: IExperiences = {
  id: 32532,
  poste: 'affable',
  ville: 'solitaire espérer biathlète',
  typeContrat: 'STAGE',
  entreprise: 'lectorat effrayer décrocher',
};

export const sampleWithNewData: NewExperiences = {
  poste: 'sale proche',
  ville: 'enseigner zzzz considérer',
  entreprise: 'en',
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
