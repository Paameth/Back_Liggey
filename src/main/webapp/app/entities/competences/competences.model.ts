import { ICandidat } from 'app/entities/candidat/candidat.model';

export interface ICompetences {
  id: number;
  nomCompetence?: string | null;
  candidat?: Pick<ICandidat, 'id'> | null;
}

export type NewCompetences = Omit<ICompetences, 'id'> & { id: null };
