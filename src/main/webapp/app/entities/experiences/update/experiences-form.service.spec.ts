import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../experiences.test-samples';

import { ExperiencesFormService } from './experiences-form.service';

describe('Experiences Form Service', () => {
  let service: ExperiencesFormService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(ExperiencesFormService);
  });

  describe('Service methods', () => {
    describe('createExperiencesFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createExperiencesFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            poste: expect.any(Object),
            ville: expect.any(Object),
            typeContrat: expect.any(Object),
            entreprise: expect.any(Object),
            candidat: expect.any(Object),
          }),
        );
      });

      it('passing IExperiences should create a new form with FormGroup', () => {
        const formGroup = service.createExperiencesFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            poste: expect.any(Object),
            ville: expect.any(Object),
            typeContrat: expect.any(Object),
            entreprise: expect.any(Object),
            candidat: expect.any(Object),
          }),
        );
      });
    });

    describe('getExperiences', () => {
      it('should return NewExperiences for default Experiences initial value', () => {
        const formGroup = service.createExperiencesFormGroup(sampleWithNewData);

        const experiences = service.getExperiences(formGroup) as any;

        expect(experiences).toMatchObject(sampleWithNewData);
      });

      it('should return NewExperiences for empty Experiences initial value', () => {
        const formGroup = service.createExperiencesFormGroup();

        const experiences = service.getExperiences(formGroup) as any;

        expect(experiences).toMatchObject({});
      });

      it('should return IExperiences', () => {
        const formGroup = service.createExperiencesFormGroup(sampleWithRequiredData);

        const experiences = service.getExperiences(formGroup) as any;

        expect(experiences).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing IExperiences should not enable id FormControl', () => {
        const formGroup = service.createExperiencesFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewExperiences should disable id FormControl', () => {
        const formGroup = service.createExperiencesFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
