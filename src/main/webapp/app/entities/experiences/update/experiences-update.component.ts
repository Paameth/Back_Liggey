import { Component, OnInit, inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRoute } from '@angular/router';
import { Observable } from 'rxjs';
import { finalize, map } from 'rxjs/operators';

import SharedModule from 'app/shared/shared.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';

import { ICandidat } from 'app/entities/candidat/candidat.model';
import { CandidatService } from 'app/entities/candidat/service/candidat.service';
import { TypeContrat } from 'app/entities/enumerations/type-contrat.model';
import { ExperiencesService } from '../service/experiences.service';
import { IExperiences } from '../experiences.model';
import { ExperiencesFormGroup, ExperiencesFormService } from './experiences-form.service';

@Component({
  selector: 'jhi-experiences-update',
  templateUrl: './experiences-update.component.html',
  imports: [SharedModule, FormsModule, ReactiveFormsModule],
})
export class ExperiencesUpdateComponent implements OnInit {
  isSaving = false;
  experiences: IExperiences | null = null;
  typeContratValues = Object.keys(TypeContrat);

  candidatsSharedCollection: ICandidat[] = [];

  protected experiencesService = inject(ExperiencesService);
  protected experiencesFormService = inject(ExperiencesFormService);
  protected candidatService = inject(CandidatService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: ExperiencesFormGroup = this.experiencesFormService.createExperiencesFormGroup();

  compareCandidat = (o1: ICandidat | null, o2: ICandidat | null): boolean => this.candidatService.compareCandidat(o1, o2);

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ experiences }) => {
      this.experiences = experiences;
      if (experiences) {
        this.updateForm(experiences);
      }

      this.loadRelationshipsOptions();
    });
  }

  previousState(): void {
    window.history.back();
  }

  save(): void {
    this.isSaving = true;
    const experiences = this.experiencesFormService.getExperiences(this.editForm);
    if (experiences.id !== null) {
      this.subscribeToSaveResponse(this.experiencesService.update(experiences));
    } else {
      this.subscribeToSaveResponse(this.experiencesService.create(experiences));
    }
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<IExperiences>>): void {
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

  protected updateForm(experiences: IExperiences): void {
    this.experiences = experiences;
    this.experiencesFormService.resetForm(this.editForm, experiences);

    this.candidatsSharedCollection = this.candidatService.addCandidatToCollectionIfMissing<ICandidat>(
      this.candidatsSharedCollection,
      experiences.candidat,
    );
  }

  protected loadRelationshipsOptions(): void {
    this.candidatService
      .query()
      .pipe(map((res: HttpResponse<ICandidat[]>) => res.body ?? []))
      .pipe(
        map((candidats: ICandidat[]) =>
          this.candidatService.addCandidatToCollectionIfMissing<ICandidat>(candidats, this.experiences?.candidat),
        ),
      )
      .subscribe((candidats: ICandidat[]) => (this.candidatsSharedCollection = candidats));
  }
}
