import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../competences.test-samples';

import { CompetencesFormService } from './competences-form.service';

describe('Competences Form Service', () => {
  let service: CompetencesFormService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(CompetencesFormService);
  });

  describe('Service methods', () => {
    describe('createCompetencesFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createCompetencesFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            nomCompetence: expect.any(Object),
            candidat: expect.any(Object),
          }),
        );
      });

      it('passing ICompetences should create a new form with FormGroup', () => {
        const formGroup = service.createCompetencesFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            nomCompetence: expect.any(Object),
            candidat: expect.any(Object),
          }),
        );
      });
    });

    describe('getCompetences', () => {
      it('should return NewCompetences for default Competences initial value', () => {
        const formGroup = service.createCompetencesFormGroup(sampleWithNewData);

        const competences = service.getCompetences(formGroup) as any;

        expect(competences).toMatchObject(sampleWithNewData);
      });

      it('should return NewCompetences for empty Competences initial value', () => {
        const formGroup = service.createCompetencesFormGroup();

        const competences = service.getCompetences(formGroup) as any;

        expect(competences).toMatchObject({});
      });

      it('should return ICompetences', () => {
        const formGroup = service.createCompetencesFormGroup(sampleWithRequiredData);

        const competences = service.getCompetences(formGroup) as any;

        expect(competences).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing ICompetences should not enable id FormControl', () => {
        const formGroup = service.createCompetencesFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewCompetences should disable id FormControl', () => {
        const formGroup = service.createCompetencesFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
