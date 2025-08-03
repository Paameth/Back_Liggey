import { IAutresRessources, NewAutresRessources } from './autres-ressources.model';

export const sampleWithRequiredData: IAutresRessources = {
  id: 20885,
};

export const sampleWithPartialData: IAutresRessources = {
  id: 15803,
  liens: 'suivant propre tout à fait',
};

export const sampleWithFullData: IAutresRessources = {
  id: 8223,
  liens: 'concernant rectorat aimable',
  fichiers: 'actionnaire',
};

export const sampleWithNewData: NewAutresRessources = {
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
