import { TestBed } from '@angular/core/testing';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { provideHttpClient } from '@angular/common/http';

import { ICompetences } from '../competences.model';
import { sampleWithFullData, sampleWithNewData, sampleWithPartialData, sampleWithRequiredData } from '../competences.test-samples';

import { CompetencesService } from './competences.service';

const requireRestSample: ICompetences = {
  ...sampleWithRequiredData,
};

describe('Competences Service', () => {
  let service: CompetencesService;
  let httpMock: HttpTestingController;
  let expectedResult: ICompetences | ICompetences[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClient(), provideHttpClientTesting()],
    });
    expectedResult = null;
    service = TestBed.inject(CompetencesService);
    httpMock = TestBed.inject(HttpTestingController);
  });

  describe('Service methods', () => {
    it('should find an element', () => {
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.find(123).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should create a Competences', () => {
      const competences = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(competences).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a Competences', () => {
      const competences = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(competences).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a Competences', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of Competences', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      httpMock.verify();
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a Competences', () => {
      const expected = true;

      service.delete(123).subscribe(resp => (expectedResult = resp.ok));

      const req = httpMock.expectOne({ method: 'DELETE' });
      req.flush({ status: 200 });
      expect(expectedResult).toBe(expected);
    });

    describe('addCompetencesToCollectionIfMissing', () => {
      it('should add a Competences to an empty array', () => {
        const competences: ICompetences = sampleWithRequiredData;
        expectedResult = service.addCompetencesToCollectionIfMissing([], competences);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(competences);
      });

      it('should not add a Competences to an array that contains it', () => {
        const competences: ICompetences = sampleWithRequiredData;
        const competencesCollection: ICompetences[] = [
          {
            ...competences,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addCompetencesToCollectionIfMissing(competencesCollection, competences);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a Competences to an array that doesn't contain it", () => {
        const competences: ICompetences = sampleWithRequiredData;
        const competencesCollection: ICompetences[] = [sampleWithPartialData];
        expectedResult = service.addCompetencesToCollectionIfMissing(competencesCollection, competences);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(competences);
      });

      it('should add only unique Competences to an array', () => {
        const competencesArray: ICompetences[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const competencesCollection: ICompetences[] = [sampleWithRequiredData];
        expectedResult = service.addCompetencesToCollectionIfMissing(competencesCollection, ...competencesArray);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const competences: ICompetences = sampleWithRequiredData;
        const competences2: ICompetences = sampleWithPartialData;
        expectedResult = service.addCompetencesToCollectionIfMissing([], competences, competences2);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(competences);
        expect(expectedResult).toContain(competences2);
      });

      it('should accept null and undefined values', () => {
        const competences: ICompetences = sampleWithRequiredData;
        expectedResult = service.addCompetencesToCollectionIfMissing([], null, competences, undefined);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(competences);
      });

      it('should return initial array if no Competences is added', () => {
        const competencesCollection: ICompetences[] = [sampleWithRequiredData];
        expectedResult = service.addCompetencesToCollectionIfMissing(competencesCollection, undefined, null);
        expect(expectedResult).toEqual(competencesCollection);
      });
    });

    describe('compareCompetences', () => {
      it('should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.compareCompetences(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('should return false if one entity is null', () => {
        const entity1 = { id: 14304 };
        const entity2 = null;

        const compareResult1 = service.compareCompetences(entity1, entity2);
        const compareResult2 = service.compareCompetences(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey differs', () => {
        const entity1 = { id: 14304 };
        const entity2 = { id: 6962 };

        const compareResult1 = service.compareCompetences(entity1, entity2);
        const compareResult2 = service.compareCompetences(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey matches', () => {
        const entity1 = { id: 14304 };
        const entity2 = { id: 14304 };

        const compareResult1 = service.compareCompetences(entity1, entity2);
        const compareResult2 = service.compareCompetences(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});
