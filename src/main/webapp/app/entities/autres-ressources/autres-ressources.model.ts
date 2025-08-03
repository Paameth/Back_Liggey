import { ICandidat } from 'app/entities/candidat/candidat.model';

export interface IAutresRessources {
  id: number;
  liens?: string | null;
  fichiers?: string | null;
  candidat?: Pick<ICandidat, 'id'> | null;
}

export type NewAutresRessources = Omit<IAutresRessources, 'id'> & { id: null };
