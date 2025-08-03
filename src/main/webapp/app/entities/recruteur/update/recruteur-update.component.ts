import { Component, OnInit, inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRoute } from '@angular/router';
import { Observable } from 'rxjs';
import { finalize, map } from 'rxjs/operators';

import SharedModule from 'app/shared/shared.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';

import { IUserProfile } from 'app/entities/user-profile/user-profile.model';
import { UserProfileService } from 'app/entities/user-profile/service/user-profile.service';
import { IRecruteur } from '../recruteur.model';
import { RecruteurService } from '../service/recruteur.service';
import { RecruteurFormGroup, RecruteurFormService } from './recruteur-form.service';

@Component({
  selector: 'jhi-recruteur-update',
  templateUrl: './recruteur-update.component.html',
  imports: [SharedModule, FormsModule, ReactiveFormsModule],
})
export class RecruteurUpdateComponent implements OnInit {
  isSaving = false;
  recruteur: IRecruteur | null = null;

  usersCollection: IUserProfile[] = [];

  protected recruteurService = inject(RecruteurService);
  protected recruteurFormService = inject(RecruteurFormService);
  protected userProfileService = inject(UserProfileService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: RecruteurFormGroup = this.recruteurFormService.createRecruteurFormGroup();

  compareUserProfile = (o1: IUserProfile | null, o2: IUserProfile | null): boolean => this.userProfileService.compareUserProfile(o1, o2);

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ recruteur }) => {
      this.recruteur = recruteur;
      if (recruteur) {
        this.updateForm(recruteur);
      }

      this.loadRelationshipsOptions();
    });
  }

  previousState(): void {
    window.history.back();
  }

  save(): void {
    this.isSaving = true;
    const recruteur = this.recruteurFormService.getRecruteur(this.editForm);
    if (recruteur.id !== null) {
      this.subscribeToSaveResponse(this.recruteurService.update(recruteur));
    } else {
      this.subscribeToSaveResponse(this.recruteurService.create(recruteur));
    }
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<IRecruteur>>): void {
    result.pipe(finalize(() => this.onSaveFinalize())).subscribe({
      next: () => this.onSaveSuccess(),
      error: () => this.onSaveError(),
    });
  }

  protected onSaveSuccess(): void {
    this.previousState();
  }

  protected onSaveError(): void {
    // Api for inheritance.
  }

  protected onSaveFinalize(): void {
    this.isSaving = false;
  }

  protected updateForm(recruteur: IRecruteur): void {
    this.recruteur = recruteur;
    this.recruteurFormService.resetForm(this.editForm, recruteur);

    this.usersCollection = this.userProfileService.addUserProfileToCollectionIfMissing<IUserProfile>(this.usersCollection, recruteur.user);
  }

  protected loadRelationshipsOptions(): void {
    this.userProfileService
      .query({ filter: 'recruteur-is-null' })
      .pipe(map((res: HttpResponse<IUserProfile[]>) => res.body ?? []))
      .pipe(
        map((userProfiles: IUserProfile[]) =>
          this.userProfileService.addUserProfileToCollectionIfMissing<IUserProfile>(userProfiles, this.recruteur?.user),
        ),
      )
      .subscribe((userProfiles: IUserProfile[]) => (this.usersCollection = userProfiles));
  }
}
