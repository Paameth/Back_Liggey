import { Component, OnInit, inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRoute } from '@angular/router';
import { Observable } from 'rxjs';
import { finalize, map } from 'rxjs/operators';

import SharedModule from 'app/shared/shared.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';

import { ICandidat } from 'app/entities/candidat/candidat.model';
import { CandidatService } from 'app/entities/candidat/service/candidat.service';
import { ICompetences } from '../competences.model';
import { CompetencesService } from '../service/competences.service';
import { CompetencesFormGroup, CompetencesFormService } from './competences-form.service';

@Component({
  selector: 'jhi-competences-update',
  templateUrl: './competences-update.component.html',
  imports: [SharedModule, FormsModule, ReactiveFormsModule],
})
export class CompetencesUpdateComponent implements OnInit {
  isSaving = false;
  competences: ICompetences | null = null;

  candidatsSharedCollection: ICandidat[] = [];

  protected competencesService = inject(CompetencesService);
  protected competencesFormService = inject(CompetencesFormService);
  protected candidatService = inject(CandidatService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: CompetencesFormGroup = this.competencesFormService.createCompetencesFormGroup();

  compareCandidat = (o1: ICandidat | null, o2: ICandidat | null): boolean => this.candidatService.compareCandidat(o1, o2);

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ competences }) => {
      this.competences = competences;
      if (competences) {
        this.updateForm(competences);
      }

      this.loadRelationshipsOptions();
    });
  }

  previousState(): void {
    window.history.back();
  }

  save(): void {
    this.isSaving = true;
    const competences = this.competencesFormService.getCompetences(this.editForm);
    if (competences.id !== null) {
      this.subscribeToSaveResponse(this.competencesService.update(competences));
    } else {
      this.subscribeToSaveResponse(this.competencesService.create(competences));
    }
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<ICompetences>>): void {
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

  protected updateForm(competences: ICompetences): void {
    this.competences = competences;
    this.competencesFormService.resetForm(this.editForm, competences);

    this.candidatsSharedCollection = this.candidatService.addCandidatToCollectionIfMissing<ICandidat>(
      this.candidatsSharedCollection,
      competences.candidat,
    );
  }

  protected loadRelationshipsOptions(): void {
    this.candidatService
      .query()
      .pipe(map((res: HttpResponse<ICandidat[]>) => res.body ?? []))
      .pipe(
        map((candidats: ICandidat[]) =>
          this.candidatService.addCandidatToCollectionIfMissing<ICandidat>(candidats, this.competences?.candidat),
        ),
      )
      .subscribe((candidats: ICandidat[]) => (this.candidatsSharedCollection = candidats));
  }
}
