import { ICandidat, NewCandidat } from './candidat.model';

export const sampleWithRequiredData: ICandidat = {
  id: 18880,
};

export const sampleWithPartialData: ICandidat = {
  id: 12083,
  cv: 'affranchir que rectorat',
  intitulePoste: 'entamer rattraper si bien que',
  ville: 'touriste à défaut de',
  salaireDesiree: 18761,
};

export const sampleWithFullData: ICandidat = {
  id: 11710,
  cv: 'dans la mesure où déjà de sorte que',
  intitulePoste: 'antagoniste direction',
  ville: 'de peur de',
  typeContratRecherche: 'CDI',
  salaireDesiree: 7364,
  statut: false,
};

export const sampleWithNewData: NewCandidat = {
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
