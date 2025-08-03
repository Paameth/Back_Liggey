import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import { IExperiences, NewExperiences } from '../experiences.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IExperiences for edit and NewExperiencesFormGroupInput for create.
 */
type ExperiencesFormGroupInput = IExperiences | PartialWithRequiredKeyOf<NewExperiences>;

type ExperiencesFormDefaults = Pick<NewExperiences, 'id'>;

type ExperiencesFormGroupContent = {
  id: FormControl<IExperiences['id'] | NewExperiences['id']>;
  poste: FormControl<IExperiences['poste']>;
  ville: FormControl<IExperiences['ville']>;
  typeContrat: FormControl<IExperiences['typeContrat']>;
  entreprise: FormControl<IExperiences['entreprise']>;
  candidat: FormControl<IExperiences['candidat']>;
};

export type ExperiencesFormGroup = FormGroup<ExperiencesFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class ExperiencesFormService {
  createExperiencesFormGroup(experiences: ExperiencesFormGroupInput = { id: null }): ExperiencesFormGroup {
    const experiencesRawValue = {
      ...this.getFormDefaults(),
      ...experiences,
    };
    return new FormGroup<ExperiencesFormGroupContent>({
      id: new FormControl(
        { value: experiencesRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      poste: new FormControl(experiencesRawValue.poste, {
        validators: [Validators.required],
      }),
      ville: new FormControl(experiencesRawValue.ville, {
        validators: [Validators.required],
      }),
      typeContrat: new FormControl(experiencesRawValue.typeContrat),
      entreprise: new FormControl(experiencesRawValue.entreprise, {
        validators: [Validators.required],
      }),
      candidat: new FormControl(experiencesRawValue.candidat),
    });
  }

  getExperiences(form: ExperiencesFormGroup): IExperiences | NewExperiences {
    return form.getRawValue() as IExperiences | NewExperiences;
  }

  resetForm(form: ExperiencesFormGroup, experiences: ExperiencesFormGroupInput): void {
    const experiencesRawValue = { ...this.getFormDefaults(), ...experiences };
    form.reset(
      {
        ...experiencesRawValue,
        id: { value: experiencesRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */,
    );
  }

  private getFormDefaults(): ExperiencesFormDefaults {
    return {
      id: null,
    };
  }
}
