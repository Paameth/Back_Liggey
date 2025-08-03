import dayjs from 'dayjs/esm';
import { ICandidat } from 'app/entities/candidat/candidat.model';

export interface IDiplomes {
  id: number;
  intituleDiplome?: string | null;
  niveau?: string | null;
  etablissement?: string | null;
  dateDebut?: dayjs.Dayjs | null;
  dateFin?: dayjs.Dayjs | null;
  candidat?: Pick<ICandidat, 'id'> | null;
}

export type NewDiplomes = Omit<IDiplomes, 'id'> & { id: null };
