import dayjs from 'dayjs/esm';
import { IOffre } from 'app/entities/offre/offre.model';
import { ICandidat } from 'app/entities/candidat/candidat.model';

export interface ICandidature {
  id: number;
  dateCandidature?: dayjs.Dayjs | null;
  offre?: Pick<IOffre, 'id'> | null;
  candidat?: Pick<ICandidat, 'id'> | null;
}

export type NewCandidature = Omit<ICandidature, 'id'> & { id: null };
