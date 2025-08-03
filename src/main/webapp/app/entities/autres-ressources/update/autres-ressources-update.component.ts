import { Component, OnInit, inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRoute } from '@angular/router';
import { Observable } from 'rxjs';
import { finalize, map } from 'rxjs/operators';

import SharedModule from 'app/shared/shared.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';

import { ICandidat } from 'app/entities/candidat/candidat.model';
import { CandidatService } from 'app/entities/candidat/service/candidat.service';
import { IAutresRessources } from '../autres-ressources.model';
import { AutresRessourcesService } from '../service/autres-ressources.service';
import { AutresRessourcesFormGroup, AutresRessourcesFormService } from './autres-ressources-form.service';

@Component({
  selector: 'jhi-autres-ressources-update',
  templateUrl: './autres-ressources-update.component.html',
  imports: [SharedModule, FormsModule, ReactiveFormsModule],
})
export class AutresRessourcesUpdateComponent implements OnInit {
  isSaving = false;
  autresRessources: IAutresRessources | null = null;

  candidatsSharedCollection: ICandidat[] = [];

  protected autresRessourcesService = inject(AutresRessourcesService);
  protected autresRessourcesFormService = inject(AutresRessourcesFormService);
  protected candidatService = inject(CandidatService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: AutresRessourcesFormGroup = this.autresRessourcesFormService.createAutresRessourcesFormGroup();

  compareCandidat = (o1: ICandidat | null, o2: ICandidat | null): boolean => this.candidatService.compareCandidat(o1, o2);

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ autresRessources }) => {
      this.autresRessources = autresRessources;
      if (autresRessources) {
        this.updateForm(autresRessources);
      }

      this.loadRelationshipsOptions();
    });
  }

  previousState(): void {
    window.history.back();
  }

  save(): void {
    this.isSaving = true;
    const autresRessources = this.autresRessourcesFormService.getAutresRessources(this.editForm);
    if (autresRessources.id !== null) {
      this.subscribeToSaveResponse(this.autresRessourcesService.update(autresRessources));
    } else {
      this.subscribeToSaveResponse(this.autresRessourcesService.create(autresRessources));
    }
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<IAutresRessources>>): void {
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

  protected updateForm(autresRessources: IAutresRessources): void {
    this.autresRessources = autresRessources;
    this.autresRessourcesFormService.resetForm(this.editForm, autresRessources);

    this.candidatsSharedCollection = this.candidatService.addCandidatToCollectionIfMissing<ICandidat>(
      this.candidatsSharedCollection,
      autresRessources.candidat,
    );
  }

  protected loadRelationshipsOptions(): void {
    this.candidatService
      .query()
      .pipe(map((res: HttpResponse<ICandidat[]>) => res.body ?? []))
      .pipe(
        map((candidats: ICandidat[]) =>
          this.candidatService.addCandidatToCollectionIfMissing<ICandidat>(candidats, this.autresRessources?.candidat),
        ),
      )
      .subscribe((candidats: ICandidat[]) => (this.candidatsSharedCollection = candidats));
  }
}
