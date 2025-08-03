import dayjs from 'dayjs/esm';

import { IUserProfile, NewUserProfile } from './user-profile.model';

export const sampleWithRequiredData: IUserProfile = {
  id: 4033,
};

export const sampleWithPartialData: IUserProfile = {
  id: 31140,
  telephone: 18055,
  dateNaissance: dayjs('2025-08-03T10:45'),
  adresse: "d'avec en plus de sans que",
};

export const sampleWithFullData: IUserProfile = {
  id: 9570,
  telephone: 24603,
  dateNaissance: dayjs('2025-08-03T18:51'),
  adresse: 'bè ouille',
};

export const sampleWithNewData: NewUserProfile = {
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
