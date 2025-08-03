import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../diplomes.test-samples';

import { DiplomesFormService } from './diplomes-form.service';

describe('Diplomes Form Service', () => {
  let service: DiplomesFormService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(DiplomesFormService);
  });

  describe('Service methods', () => {
    describe('createDiplomesFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createDiplomesFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            intituleDiplome: expect.any(Object),
            niveau: expect.any(Object),
            etablissement: expect.any(Object),
            dateDebut: expect.any(Object),
            dateFin: expect.any(Object),
            candidat: expect.any(Object),
          }),
        );
      });

      it('passing IDiplomes should create a new form with FormGroup', () => {
        const formGroup = service.createDiplomesFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            intituleDiplome: expect.any(Object),
            niveau: expect.any(Object),
            etablissement: expect.any(Object),
            dateDebut: expect.any(Object),
            dateFin: expect.any(Object),
            candidat: expect.any(Object),
          }),
        );
      });
    });

    describe('getDiplomes', () => {
      it('should return NewDiplomes for default Diplomes initial value', () => {
        const formGroup = service.createDiplomesFormGroup(sampleWithNewData);

        const diplomes = service.getDiplomes(formGroup) as any;

        expect(diplomes).toMatchObject(sampleWithNewData);
      });

      it('should return NewDiplomes for empty Diplomes initial value', () => {
        const formGroup = service.createDiplomesFormGroup();

        const diplomes = service.getDiplomes(formGroup) as any;

        expect(diplomes).toMatchObject({});
      });

      it('should return IDiplomes', () => {
        const formGroup = service.createDiplomesFormGroup(sampleWithRequiredData);

        const diplomes = service.getDiplomes(formGroup) as any;

        expect(diplomes).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing IDiplomes should not enable id FormControl', () => {
        const formGroup = service.createDiplomesFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewDiplomes should disable id FormControl', () => {
        const formGroup = service.createDiplomesFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
