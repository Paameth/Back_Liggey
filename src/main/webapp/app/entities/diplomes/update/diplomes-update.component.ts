import { Component, OnInit, inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRoute } from '@angular/router';
import { Observable } from 'rxjs';
import { finalize, map } from 'rxjs/operators';

import SharedModule from 'app/shared/shared.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';

import { ICandidat } from 'app/entities/candidat/candidat.model';
import { CandidatService } from 'app/entities/candidat/service/candidat.service';
import { IDiplomes } from '../diplomes.model';
import { DiplomesService } from '../service/diplomes.service';
import { DiplomesFormGroup, DiplomesFormService } from './diplomes-form.service';

@Component({
  selector: 'jhi-diplomes-update',
  templateUrl: './diplomes-update.component.html',
  imports: [SharedModule, FormsModule, ReactiveFormsModule],
})
export class DiplomesUpdateComponent implements OnInit {
  isSaving = false;
  diplomes: IDiplomes | null = null;

  candidatsSharedCollection: ICandidat[] = [];

  protected diplomesService = inject(DiplomesService);
  protected diplomesFormService = inject(DiplomesFormService);
  protected candidatService = inject(CandidatService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: DiplomesFormGroup = this.diplomesFormService.createDiplomesFormGroup();

  compareCandidat = (o1: ICandidat | null, o2: ICandidat | null): boolean => this.candidatService.compareCandidat(o1, o2);

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ diplomes }) => {
      this.diplomes = diplomes;
      if (diplomes) {
        this.updateForm(diplomes);
      }

      this.loadRelationshipsOptions();
    });
  }

  previousState(): void {
    window.history.back();
  }

  save(): void {
    this.isSaving = true;
    const diplomes = this.diplomesFormService.getDiplomes(this.editForm);
    if (diplomes.id !== null) {
      this.subscribeToSaveResponse(this.diplomesService.update(diplomes));
    } else {
      this.subscribeToSaveResponse(this.diplomesService.create(diplomes));
    }
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<IDiplomes>>): void {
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

  protected updateForm(diplomes: IDiplomes): void {
    this.diplomes = diplomes;
    this.diplomesFormService.resetForm(this.editForm, diplomes);

    this.candidatsSharedCollection = this.candidatService.addCandidatToCollectionIfMissing<ICandidat>(
      this.candidatsSharedCollection,
      diplomes.candidat,
    );
  }

  protected loadRelationshipsOptions(): void {
    this.candidatService
      .query()
      .pipe(map((res: HttpResponse<ICandidat[]>) => res.body ?? []))
      .pipe(
        map((candidats: ICandidat[]) =>
          this.candidatService.addCandidatToCollectionIfMissing<ICandidat>(candidats, this.diplomes?.candidat),
        ),
      )
      .subscribe((candidats: ICandidat[]) => (this.candidatsSharedCollection = candidats));
  }
}
