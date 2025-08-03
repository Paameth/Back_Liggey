import { TestBed } from '@angular/core/testing';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { provideHttpClient } from '@angular/common/http';

import { IAutresRessources } from '../autres-ressources.model';
import { sampleWithFullData, sampleWithNewData, sampleWithPartialData, sampleWithRequiredData } from '../autres-ressources.test-samples';

import { AutresRessourcesService } from './autres-ressources.service';

const requireRestSample: IAutresRessources = {
  ...sampleWithRequiredData,
};

describe('AutresRessources Service', () => {
  let service: AutresRessourcesService;
  let httpMock: HttpTestingController;
  let expectedResult: IAutresRessources | IAutresRessources[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClient(), provideHttpClientTesting()],
    });
    expectedResult = null;
    service = TestBed.inject(AutresRessourcesService);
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

    it('should create a AutresRessources', () => {
      const autresRessources = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(autresRessources).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a AutresRessources', () => {
      const autresRessources = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(autresRessources).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a AutresRessources', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of AutresRessources', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      httpMock.verify();
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a AutresRessources', () => {
      const expected = true;

      service.delete(123).subscribe(resp => (expectedResult = resp.ok));

      const req = httpMock.expectOne({ method: 'DELETE' });
      req.flush({ status: 200 });
      expect(expectedResult).toBe(expected);
    });

    describe('addAutresRessourcesToCollectionIfMissing', () => {
      it('should add a AutresRessources to an empty array', () => {
        const autresRessources: IAutresRessources = sampleWithRequiredData;
        expectedResult = service.addAutresRessourcesToCollectionIfMissing([], autresRessources);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(autresRessources);
      });

      it('should not add a AutresRessources to an array that contains it', () => {
        const autresRessources: IAutresRessources = sampleWithRequiredData;
        const autresRessourcesCollection: IAutresRessources[] = [
          {
            ...autresRessources,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addAutresRessourcesToCollectionIfMissing(autresRessourcesCollection, autresRessources);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a AutresRessources to an array that doesn't contain it", () => {
        const autresRessources: IAutresRessources = sampleWithRequiredData;
        const autresRessourcesCollection: IAutresRessources[] = [sampleWithPartialData];
        expectedResult = service.addAutresRessourcesToCollectionIfMissing(autresRessourcesCollection, autresRessources);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(autresRessources);
      });

      it('should add only unique AutresRessources to an array', () => {
        const autresRessourcesArray: IAutresRessources[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const autresRessourcesCollection: IAutresRessources[] = [sampleWithRequiredData];
        expectedResult = service.addAutresRessourcesToCollectionIfMissing(autresRessourcesCollection, ...autresRessourcesArray);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const autresRessources: IAutresRessources = sampleWithRequiredData;
        const autresRessources2: IAutresRessources = sampleWithPartialData;
        expectedResult = service.addAutresRessourcesToCollectionIfMissing([], autresRessources, autresRessources2);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(autresRessources);
        expect(expectedResult).toContain(autresRessources2);
      });

      it('should accept null and undefined values', () => {
        const autresRessources: IAutresRessources = sampleWithRequiredData;
        expectedResult = service.addAutresRessourcesToCollectionIfMissing([], null, autresRessources, undefined);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(autresRessources);
      });

      it('should return initial array if no AutresRessources is added', () => {
        const autresRessourcesCollection: IAutresRessources[] = [sampleWithRequiredData];
        expectedResult = service.addAutresRessourcesToCollectionIfMissing(autresRessourcesCollection, undefined, null);
        expect(expectedResult).toEqual(autresRessourcesCollection);
      });
    });

    describe('compareAutresRessources', () => {
      it('should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.compareAutresRessources(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('should return false if one entity is null', () => {
        const entity1 = { id: 7636 };
        const entity2 = null;

        const compareResult1 = service.compareAutresRessources(entity1, entity2);
        const compareResult2 = service.compareAutresRessources(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey differs', () => {
        const entity1 = { id: 7636 };
        const entity2 = { id: 13182 };

        const compareResult1 = service.compareAutresRessources(entity1, entity2);
        const compareResult2 = service.compareAutresRessources(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey matches', () => {
        const entity1 = { id: 7636 };
        const entity2 = { id: 7636 };

        const compareResult1 = service.compareAutresRessources(entity1, entity2);
        const compareResult2 = service.compareAutresRessources(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});
