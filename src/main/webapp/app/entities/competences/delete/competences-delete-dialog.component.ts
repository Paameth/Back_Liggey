import { Component, inject } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { NgbActiveModal } from '@ng-bootstrap/ng-bootstrap';

import SharedModule from 'app/shared/shared.module';
import { ITEM_DELETED_EVENT } from 'app/config/navigation.constants';
import { ICompetences } from '../competences.model';
import { CompetencesService } from '../service/competences.service';

@Component({
  templateUrl: './competences-delete-dialog.component.html',
  imports: [SharedModule, FormsModule],
})
export class CompetencesDeleteDialogComponent {
  competences?: ICompetences;

  protected competencesService = inject(CompetencesService);
  protected activeModal = inject(NgbActiveModal);

  cancel(): void {
    this.activeModal.dismiss();
  }

  confirmDelete(id: number): void {
    this.competencesService.delete(id).subscribe(() => {
      this.activeModal.close(ITEM_DELETED_EVENT);
    });
  }
}
