import dayjs from 'dayjs/esm';

import { ICandidature, NewCandidature } from './candidature.model';

export const sampleWithRequiredData: ICandidature = {
  id: 28558,
};

export const sampleWithPartialData: ICandidature = {
  id: 27809,
  dateCandidature: dayjs('2025-08-03T07:00'),
};

export const sampleWithFullData: ICandidature = {
  id: 23153,
  dateCandidature: dayjs('2025-08-03T21:08'),
};

export const sampleWithNewData: NewCandidature = {
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
