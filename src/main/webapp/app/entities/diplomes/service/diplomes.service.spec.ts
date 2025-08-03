import { TestBed } from '@angular/core/testing';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { provideHttpClient } from '@angular/common/http';

import { IDiplomes } from '../diplomes.model';
import { sampleWithFullData, sampleWithNewData, sampleWithPartialData, sampleWithRequiredData } from '../diplomes.test-samples';

import { DiplomesService, RestDiplomes } from './diplomes.service';

const requireRestSample: RestDiplomes = {
  ...sampleWithRequiredData,
  dateDebut: sampleWithRequiredData.dateDebut?.toJSON(),
  dateFin: sampleWithRequiredData.dateFin?.toJSON(),
};

describe('Diplomes Service', () => {
  let service: DiplomesService;
  let httpMock: HttpTestingController;
  let expectedResult: IDiplomes | IDiplomes[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClient(), provideHttpClientTesting()],
    });
    expectedResult = null;
    service = TestBed.inject(DiplomesService);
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

    it('should create a Diplomes', () => {
      const diplomes = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(diplomes).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a Diplomes', () => {
      const diplomes = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(diplomes).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a Diplomes', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of Diplomes', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      httpMock.verify();
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a Diplomes', () => {
      const expected = true;

      service.delete(123).subscribe(resp => (expectedResult = resp.ok));

      const req = httpMock.expectOne({ method: 'DELETE' });
      req.flush({ status: 200 });
      expect(expectedResult).toBe(expected);
    });

    describe('addDiplomesToCollectionIfMissing', () => {
      it('should add a Diplomes to an empty array', () => {
        const diplomes: IDiplomes = sampleWithRequiredData;
        expectedResult = service.addDiplomesToCollectionIfMissing([], diplomes);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(diplomes);
      });

      it('should not add a Diplomes to an array that contains it', () => {
        const diplomes: IDiplomes = sampleWithRequiredData;
        const diplomesCollection: IDiplomes[] = [
          {
            ...diplomes,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addDiplomesToCollectionIfMissing(diplomesCollection, diplomes);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a Diplomes to an array that doesn't contain it", () => {
        const diplomes: IDiplomes = sampleWithRequiredData;
        const diplomesCollection: IDiplomes[] = [sampleWithPartialData];
        expectedResult = service.addDiplomesToCollectionIfMissing(diplomesCollection, diplomes);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(diplomes);
      });

      it('should add only unique Diplomes to an array', () => {
        const diplomesArray: IDiplomes[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const diplomesCollection: IDiplomes[] = [sampleWithRequiredData];
        expectedResult = service.addDiplomesToCollectionIfMissing(diplomesCollection, ...diplomesArray);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const diplomes: IDiplomes = sampleWithRequiredData;
        const diplomes2: IDiplomes = sampleWithPartialData;
        expectedResult = service.addDiplomesToCollectionIfMissing([], diplomes, diplomes2);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(diplomes);
        expect(expectedResult).toContain(diplomes2);
      });

      it('should accept null and undefined values', () => {
        const diplomes: IDiplomes = sampleWithRequiredData;
        expectedResult = service.addDiplomesToCollectionIfMissing([], null, diplomes, undefined);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(diplomes);
      });

      it('should return initial array if no Diplomes is added', () => {
        const diplomesCollection: IDiplomes[] = [sampleWithRequiredData];
        expectedResult = service.addDiplomesToCollectionIfMissing(diplomesCollection, undefined, null);
        expect(expectedResult).toEqual(diplomesCollection);
      });
    });

    describe('compareDiplomes', () => {
      it('should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.compareDiplomes(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('should return false if one entity is null', () => {
        const entity1 = { id: 26590 };
        const entity2 = null;

        const compareResult1 = service.compareDiplomes(entity1, entity2);
        const compareResult2 = service.compareDiplomes(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey differs', () => {
        const entity1 = { id: 26590 };
        const entity2 = { id: 14164 };

        const compareResult1 = service.compareDiplomes(entity1, entity2);
        const compareResult2 = service.compareDiplomes(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey matches', () => {
        const entity1 = { id: 26590 };
        const entity2 = { id: 26590 };

        const compareResult1 = service.compareDiplomes(entity1, entity2);
        const compareResult2 = service.compareDiplomes(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});
