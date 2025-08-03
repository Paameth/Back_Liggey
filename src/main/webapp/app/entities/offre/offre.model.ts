import dayjs from 'dayjs/esm';
import { IRecruteur } from 'app/entities/recruteur/recruteur.model';
import { TypeContrat } from 'app/entities/enumerations/type-contrat.model';

export interface IOffre {
  id: number;
  intitule?: string | null;
  description?: string | null;
  typeContrat?: keyof typeof TypeContrat | null;
  poste?: string | null;
  photo?: string | null;
  localisation?: string | null;
  remuneration?: number | null;
  datePublication?: dayjs.Dayjs | null;
  dateExpiration?: dayjs.Dayjs | null;
  nombrePostes?: number | null;
  statut?: boolean | null;
  recruteur?: Pick<IRecruteur, 'id'> | null;
}

export type NewOffre = Omit<IOffre, 'id'> & { id: null };
