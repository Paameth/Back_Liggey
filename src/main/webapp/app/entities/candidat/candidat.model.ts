import { IUserProfile } from 'app/entities/user-profile/user-profile.model';
import { TypeContrat } from 'app/entities/enumerations/type-contrat.model';

export interface ICandidat {
  id: number;
  cv?: string | null;
  intitulePoste?: string | null;
  ville?: string | null;
  typeContratRecherche?: keyof typeof TypeContrat | null;
  salaireDesiree?: number | null;
  statut?: boolean | null;
  user?: Pick<IUserProfile, 'id'> | null;
}

export type NewCandidat = Omit<ICandidat, 'id'> & { id: null };
