import { IUserProfile } from 'app/entities/user-profile/user-profile.model';

export interface IRecruteur {
  id: number;
  nomEntreprise?: string | null;
  secteurEntreprise?: string | null;
  user?: Pick<IUserProfile, 'id'> | null;
}

export type NewRecruteur = Omit<IRecruteur, 'id'> & { id: null };
