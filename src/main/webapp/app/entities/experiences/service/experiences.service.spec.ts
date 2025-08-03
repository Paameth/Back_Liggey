import { TestBed } from '@angular/core/testing';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { provideHttpClient } from '@angular/common/http';

import { IExperiences } from '../experiences.model';
import { sampleWithFullData, sampleWithNewData, sampleWithPartialData, sampleWithRequiredData } from '../experiences.test-samples';

import { ExperiencesService } from './experiences.service';

const requireRestSample: IExperiences = {
  ...sampleWithRequiredData,
};

describe('Experiences Service', () => {
  let service: ExperiencesService;
  let httpMock: HttpTestingController;
  let expectedResult: IExperiences | IExperiences[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClient(), provideHttpClientTesting()],
    });
    expectedResult = null;
    service = TestBed.inject(ExperiencesService);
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

    it('should create a Experiences', () => {
      const experiences = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(experiences).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a Experiences', () => {
      const experiences = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(experiences).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a Experiences', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of Experiences', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      httpMock.verify();
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a Experiences', () => {
      const expected = true;

      service.delete(123).subscribe(resp => (expectedResult = resp.ok));

      const req = httpMock.expectOne({ method: 'DELETE' });
      req.flush({ status: 200 });
      expect(expectedResult).toBe(expected);
    });

    describe('addExperiencesToCollectionIfMissing', () => {
      it('should add a Experiences to an empty array', () => {
        const experiences: IExperiences = sampleWithRequiredData;
        expectedResult = service.addExperiencesToCollectionIfMissing([], experiences);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(experiences);
      });

      it('should not add a Experiences to an array that contains it', () => {
        const experiences: IExperiences = sampleWithRequiredData;
        const experiencesCollection: IExperiences[] = [
          {
            ...experiences,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addExperiencesToCollectionIfMissing(experiencesCollection, experiences);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a Experiences to an array that doesn't contain it", () => {
        const experiences: IExperiences = sampleWithRequiredData;
        const experiencesCollection: IExperiences[] = [sampleWithPartialData];
        expectedResult = service.addExperiencesToCollectionIfMissing(experiencesCollection, experiences);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(experiences);
      });

      it('should add only unique Experiences to an array', () => {
        const experiencesArray: IExperiences[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const experiencesCollection: IExperiences[] = [sampleWithRequiredData];
        expectedResult = service.addExperiencesToCollectionIfMissing(experiencesCollection, ...experiencesArray);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const experiences: IExperiences = sampleWithRequiredData;
        const experiences2: IExperiences = sampleWithPartialData;
        expectedResult = service.addExperiencesToCollectionIfMissing([], experiences, experiences2);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(experiences);
        expect(expectedResult).toContain(experiences2);
      });

      it('should accept null and undefined values', () => {
        const experiences: IExperiences = sampleWithRequiredData;
        expectedResult = service.addExperiencesToCollectionIfMissing([], null, experiences, undefined);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(experiences);
      });

      it('should return initial array if no Experiences is added', () => {
        const experiencesCollection: IExperiences[] = [sampleWithRequiredData];
        expectedResult = service.addExperiencesToCollectionIfMissing(experiencesCollection, undefined, null);
        expect(expectedResult).toEqual(experiencesCollection);
      });
    });

    describe('compareExperiences', () => {
      it('should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.compareExperiences(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('should return false if one entity is null', () => {
        const entity1 = { id: 16008 };
        const entity2 = null;

        const compareResult1 = service.compareExperiences(entity1, entity2);
        const compareResult2 = service.compareExperiences(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey differs', () => {
        const entity1 = { id: 16008 };
        const entity2 = { id: 29834 };

        const compareResult1 = service.compareExperiences(entity1, entity2);
        const compareResult2 = service.compareExperiences(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey matches', () => {
        const entity1 = { id: 16008 };
        const entity2 = { id: 16008 };

        const compareResult1 = service.compareExperiences(entity1, entity2);
        const compareResult2 = service.compareExperiences(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});
