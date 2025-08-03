import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../autres-ressources.test-samples';

import { AutresRessourcesFormService } from './autres-ressources-form.service';

describe('AutresRessources Form Service', () => {
  let service: AutresRessourcesFormService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(AutresRessourcesFormService);
  });

  describe('Service methods', () => {
    describe('createAutresRessourcesFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createAutresRessourcesFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            liens: expect.any(Object),
            fichiers: expect.any(Object),
            candidat: expect.any(Object),
          }),
        );
      });

      it('passing IAutresRessources should create a new form with FormGroup', () => {
        const formGroup = service.createAutresRessourcesFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            liens: expect.any(Object),
            fichiers: expect.any(Object),
            candidat: expect.any(Object),
          }),
        );
      });
    });

    describe('getAutresRessources', () => {
      it('should return NewAutresRessources for default AutresRessources initial value', () => {
        const formGroup = service.createAutresRessourcesFormGroup(sampleWithNewData);

        const autresRessources = service.getAutresRessources(formGroup) as any;

        expect(autresRessources).toMatchObject(sampleWithNewData);
      });

      it('should return NewAutresRessources for empty AutresRessources initial value', () => {
        const formGroup = service.createAutresRessourcesFormGroup();

        const autresRessources = service.getAutresRessources(formGroup) as any;

        expect(autresRessources).toMatchObject({});
      });

      it('should return IAutresRessources', () => {
        const formGroup = service.createAutresRessourcesFormGroup(sampleWithRequiredData);

        const autresRessources = service.getAutresRessources(formGroup) as any;

        expect(autresRessources).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing IAutresRessources should not enable id FormControl', () => {
        const formGroup = service.createAutresRessourcesFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewAutresRessources should disable id FormControl', () => {
        const formGroup = service.createAutresRessourcesFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
