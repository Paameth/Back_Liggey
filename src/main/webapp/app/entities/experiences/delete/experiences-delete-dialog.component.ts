import { Component, inject } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { NgbActiveModal } from '@ng-bootstrap/ng-bootstrap';

import SharedModule from 'app/shared/shared.module';
import { ITEM_DELETED_EVENT } from 'app/config/navigation.constants';
import { IExperiences } from '../experiences.model';
import { ExperiencesService } from '../service/experiences.service';

@Component({
  templateUrl: './experiences-delete-dialog.component.html',
  imports: [SharedModule, FormsModule],
})
export class ExperiencesDeleteDialogComponent {
  experiences?: IExperiences;

  protected experiencesService = inject(ExperiencesService);
  protected activeModal = inject(NgbActiveModal);

  cancel(): void {
    this.activeModal.dismiss();
  }

  confirmDelete(id: number): void {
    this.experiencesService.delete(id).subscribe(() => {
      this.activeModal.close(ITEM_DELETED_EVENT);
    });
  }
}
