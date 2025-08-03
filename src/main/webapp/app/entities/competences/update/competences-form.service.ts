import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import { ICompetences, NewCompetences } from '../competences.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts ICompetences for edit and NewCompetencesFormGroupInput for create.
 */
type CompetencesFormGroupInput = ICompetences | PartialWithRequiredKeyOf<NewCompetences>;

type CompetencesFormDefaults = Pick<NewCompetences, 'id'>;

type CompetencesFormGroupContent = {
  id: FormControl<ICompetences['id'] | NewCompetences['id']>;
  nomCompetence: FormControl<ICompetences['nomCompetence']>;
  candidat: FormControl<ICompetences['candidat']>;
};

export type CompetencesFormGroup = FormGroup<CompetencesFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class CompetencesFormService {
  createCompetencesFormGroup(competences: CompetencesFormGroupInput = { id: null }): CompetencesFormGroup {
    const competencesRawValue = {
      ...this.getFormDefaults(),
      ...competences,
    };
    return new FormGroup<CompetencesFormGroupContent>({
      id: new FormControl(
        { value: competencesRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      nomCompetence: new FormControl(competencesRawValue.nomCompetence),
      candidat: new FormControl(competencesRawValue.candidat),
    });
  }

  getCompetences(form: CompetencesFormGroup): ICompetences | NewCompetences {
    return form.getRawValue() as ICompetences | NewCompetences;
  }

  resetForm(form: CompetencesFormGroup, competences: CompetencesFormGroupInput): void {
    const competencesRawValue = { ...this.getFormDefaults(), ...competences };
    form.reset(
      {
        ...competencesRawValue,
        id: { value: competencesRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */,
    );
  }

  private getFormDefaults(): CompetencesFormDefaults {
    return {
      id: null,
    };
  }
}
