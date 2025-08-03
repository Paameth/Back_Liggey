import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import dayjs from 'dayjs/esm';
import { DATE_TIME_FORMAT } from 'app/config/input.constants';
import { IDiplomes, NewDiplomes } from '../diplomes.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IDiplomes for edit and NewDiplomesFormGroupInput for create.
 */
type DiplomesFormGroupInput = IDiplomes | PartialWithRequiredKeyOf<NewDiplomes>;

/**
 * Type that converts some properties for forms.
 */
type FormValueOf<T extends IDiplomes | NewDiplomes> = Omit<T, 'dateDebut' | 'dateFin'> & {
  dateDebut?: string | null;
  dateFin?: string | null;
};

type DiplomesFormRawValue = FormValueOf<IDiplomes>;

type NewDiplomesFormRawValue = FormValueOf<NewDiplomes>;

type DiplomesFormDefaults = Pick<NewDiplomes, 'id' | 'dateDebut' | 'dateFin'>;

type DiplomesFormGroupContent = {
  id: FormControl<DiplomesFormRawValue['id'] | NewDiplomes['id']>;
  intituleDiplome: FormControl<DiplomesFormRawValue['intituleDiplome']>;
  niveau: FormControl<DiplomesFormRawValue['niveau']>;
  etablissement: FormControl<DiplomesFormRawValue['etablissement']>;
  dateDebut: FormControl<DiplomesFormRawValue['dateDebut']>;
  dateFin: FormControl<DiplomesFormRawValue['dateFin']>;
  candidat: FormControl<DiplomesFormRawValue['candidat']>;
};

export type DiplomesFormGroup = FormGroup<DiplomesFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class DiplomesFormService {
  createDiplomesFormGroup(diplomes: DiplomesFormGroupInput = { id: null }): DiplomesFormGroup {
    const diplomesRawValue = this.convertDiplomesToDiplomesRawValue({
      ...this.getFormDefaults(),
      ...diplomes,
    });
    return new FormGroup<DiplomesFormGroupContent>({
      id: new FormControl(
        { value: diplomesRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      intituleDiplome: new FormControl(diplomesRawValue.intituleDiplome),
      niveau: new FormControl(diplomesRawValue.niveau),
      etablissement: new FormControl(diplomesRawValue.etablissement),
      dateDebut: new FormControl(diplomesRawValue.dateDebut),
      dateFin: new FormControl(diplomesRawValue.dateFin),
      candidat: new FormControl(diplomesRawValue.candidat),
    });
  }

  getDiplomes(form: DiplomesFormGroup): IDiplomes | NewDiplomes {
    return this.convertDiplomesRawValueToDiplomes(form.getRawValue() as DiplomesFormRawValue | NewDiplomesFormRawValue);
  }

  resetForm(form: DiplomesFormGroup, diplomes: DiplomesFormGroupInput): void {
    const diplomesRawValue = this.convertDiplomesToDiplomesRawValue({ ...this.getFormDefaults(), ...diplomes });
    form.reset(
      {
        ...diplomesRawValue,
        id: { value: diplomesRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */,
    );
  }

  private getFormDefaults(): DiplomesFormDefaults {
    const currentTime = dayjs();

    return {
      id: null,
      dateDebut: currentTime,
      dateFin: currentTime,
    };
  }

  private convertDiplomesRawValueToDiplomes(rawDiplomes: DiplomesFormRawValue | NewDiplomesFormRawValue): IDiplomes | NewDiplomes {
    return {
      ...rawDiplomes,
      dateDebut: dayjs(rawDiplomes.dateDebut, DATE_TIME_FORMAT),
      dateFin: dayjs(rawDiplomes.dateFin, DATE_TIME_FORMAT),
    };
  }

  private convertDiplomesToDiplomesRawValue(
    diplomes: IDiplomes | (Partial<NewDiplomes> & DiplomesFormDefaults),
  ): DiplomesFormRawValue | PartialWithRequiredKeyOf<NewDiplomesFormRawValue> {
    return {
      ...diplomes,
      dateDebut: diplomes.dateDebut ? diplomes.dateDebut.format(DATE_TIME_FORMAT) : undefined,
      dateFin: diplomes.dateFin ? diplomes.dateFin.format(DATE_TIME_FORMAT) : undefined,
    };
  }
}
