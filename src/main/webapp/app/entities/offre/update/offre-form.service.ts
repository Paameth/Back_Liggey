import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import dayjs from 'dayjs/esm';
import { DATE_TIME_FORMAT } from 'app/config/input.constants';
import { IOffre, NewOffre } from '../offre.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IOffre for edit and NewOffreFormGroupInput for create.
 */
type OffreFormGroupInput = IOffre | PartialWithRequiredKeyOf<NewOffre>;

/**
 * Type that converts some properties for forms.
 */
type FormValueOf<T extends IOffre | NewOffre> = Omit<T, 'datePublication' | 'dateExpiration'> & {
  datePublication?: string | null;
  dateExpiration?: string | null;
};

type OffreFormRawValue = FormValueOf<IOffre>;

type NewOffreFormRawValue = FormValueOf<NewOffre>;

type OffreFormDefaults = Pick<NewOffre, 'id' | 'datePublication' | 'dateExpiration' | 'statut'>;

type OffreFormGroupContent = {
  id: FormControl<OffreFormRawValue['id'] | NewOffre['id']>;
  intitule: FormControl<OffreFormRawValue['intitule']>;
  description: FormControl<OffreFormRawValue['description']>;
  typeContrat: FormControl<OffreFormRawValue['typeContrat']>;
  poste: FormControl<OffreFormRawValue['poste']>;
  photo: FormControl<OffreFormRawValue['photo']>;
  localisation: FormControl<OffreFormRawValue['localisation']>;
  remuneration: FormControl<OffreFormRawValue['remuneration']>;
  datePublication: FormControl<OffreFormRawValue['datePublication']>;
  dateExpiration: FormControl<OffreFormRawValue['dateExpiration']>;
  nombrePostes: FormControl<OffreFormRawValue['nombrePostes']>;
  statut: FormControl<OffreFormRawValue['statut']>;
  recruteur: FormControl<OffreFormRawValue['recruteur']>;
};

export type OffreFormGroup = FormGroup<OffreFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class OffreFormService {
  createOffreFormGroup(offre: OffreFormGroupInput = { id: null }): OffreFormGroup {
    const offreRawValue = this.convertOffreToOffreRawValue({
      ...this.getFormDefaults(),
      ...offre,
    });
    return new FormGroup<OffreFormGroupContent>({
      id: new FormControl(
        { value: offreRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      intitule: new FormControl(offreRawValue.intitule, {
        validators: [Validators.required],
      }),
      description: new FormControl(offreRawValue.description, {
        validators: [Validators.required],
      }),
      typeContrat: new FormControl(offreRawValue.typeContrat, {
        validators: [Validators.required],
      }),
      poste: new FormControl(offreRawValue.poste, {
        validators: [Validators.required],
      }),
      photo: new FormControl(offreRawValue.photo),
      localisation: new FormControl(offreRawValue.localisation, {
        validators: [Validators.required],
      }),
      remuneration: new FormControl(offreRawValue.remuneration, {
        validators: [Validators.required],
      }),
      datePublication: new FormControl(offreRawValue.datePublication, {
        validators: [Validators.required],
      }),
      dateExpiration: new FormControl(offreRawValue.dateExpiration),
      nombrePostes: new FormControl(offreRawValue.nombrePostes),
      statut: new FormControl(offreRawValue.statut, {
        validators: [Validators.required],
      }),
      recruteur: new FormControl(offreRawValue.recruteur),
    });
  }

  getOffre(form: OffreFormGroup): IOffre | NewOffre {
    return this.convertOffreRawValueToOffre(form.getRawValue() as OffreFormRawValue | NewOffreFormRawValue);
  }

  resetForm(form: OffreFormGroup, offre: OffreFormGroupInput): void {
    const offreRawValue = this.convertOffreToOffreRawValue({ ...this.getFormDefaults(), ...offre });
    form.reset(
      {
        ...offreRawValue,
        id: { value: offreRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */,
    );
  }

  private getFormDefaults(): OffreFormDefaults {
    const currentTime = dayjs();

    return {
      id: null,
      datePublication: currentTime,
      dateExpiration: currentTime,
      statut: false,
    };
  }

  private convertOffreRawValueToOffre(rawOffre: OffreFormRawValue | NewOffreFormRawValue): IOffre | NewOffre {
    return {
      ...rawOffre,
      datePublication: dayjs(rawOffre.datePublication, DATE_TIME_FORMAT),
      dateExpiration: dayjs(rawOffre.dateExpiration, DATE_TIME_FORMAT),
    };
  }

  private convertOffreToOffreRawValue(
    offre: IOffre | (Partial<NewOffre> & OffreFormDefaults),
  ): OffreFormRawValue | PartialWithRequiredKeyOf<NewOffreFormRawValue> {
    return {
      ...offre,
      datePublication: offre.datePublication ? offre.datePublication.format(DATE_TIME_FORMAT) : undefined,
      dateExpiration: offre.dateExpiration ? offre.dateExpiration.format(DATE_TIME_FORMAT) : undefined,
    };
  }
}
