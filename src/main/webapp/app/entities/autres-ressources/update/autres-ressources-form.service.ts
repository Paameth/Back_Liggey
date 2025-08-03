import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import { IAutresRessources, NewAutresRessources } from '../autres-ressources.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IAutresRessources for edit and NewAutresRessourcesFormGroupInput for create.
 */
type AutresRessourcesFormGroupInput = IAutresRessources | PartialWithRequiredKeyOf<NewAutresRessources>;

type AutresRessourcesFormDefaults = Pick<NewAutresRessources, 'id'>;

type AutresRessourcesFormGroupContent = {
  id: FormControl<IAutresRessources['id'] | NewAutresRessources['id']>;
  liens: FormControl<IAutresRessources['liens']>;
  fichiers: FormControl<IAutresRessources['fichiers']>;
  candidat: FormControl<IAutresRessources['candidat']>;
};

export type AutresRessourcesFormGroup = FormGroup<AutresRessourcesFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class AutresRessourcesFormService {
  createAutresRessourcesFormGroup(autresRessources: AutresRessourcesFormGroupInput = { id: null }): AutresRessourcesFormGroup {
    const autresRessourcesRawValue = {
      ...this.getFormDefaults(),
      ...autresRessources,
    };
    return new FormGroup<AutresRessourcesFormGroupContent>({
      id: new FormControl(
        { value: autresRessourcesRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      liens: new FormControl(autresRessourcesRawValue.liens),
      fichiers: new FormControl(autresRessourcesRawValue.fichiers),
      candidat: new FormControl(autresRessourcesRawValue.candidat),
    });
  }

  getAutresRessources(form: AutresRessourcesFormGroup): IAutresRessources | NewAutresRessources {
    return form.getRawValue() as IAutresRessources | NewAutresRessources;
  }

  resetForm(form: AutresRessourcesFormGroup, autresRessources: AutresRessourcesFormGroupInput): void {
    const autresRessourcesRawValue = { ...this.getFormDefaults(), ...autresRessources };
    form.reset(
      {
        ...autresRessourcesRawValue,
        id: { value: autresRessourcesRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */,
    );
  }

  private getFormDefaults(): AutresRessourcesFormDefaults {
    return {
      id: null,
    };
  }
}
