import { ICandidat } from 'app/entities/candidat/candidat.model';
import { TypeContrat } from 'app/entities/enumerations/type-contrat.model';

export interface IExperiences {
  id: number;
  poste?: string | null;
  ville?: string | null;
  typeContrat?: keyof typeof TypeContrat | null;
  entreprise?: string | null;
  candidat?: Pick<ICandidat, 'id'> | null;
}

export type NewExperiences = Omit<IExperiences, 'id'> & { id: null };
