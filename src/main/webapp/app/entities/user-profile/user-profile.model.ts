import dayjs from 'dayjs/esm';
import { IUser } from 'app/entities/user/user.model';

export interface IUserProfile {
  id: number;
  telephone?: number | null;
  dateNaissance?: dayjs.Dayjs | null;
  adresse?: string | null;
  user?: Pick<IUser, 'id'> | null;
}

export type NewUserProfile = Omit<IUserProfile, 'id'> & { id: null };
