import { Component, inject } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { NgbActiveModal } from '@ng-bootstrap/ng-bootstrap';

import SharedModule from 'app/shared/shared.module';
import { ITEM_DELETED_EVENT } from 'app/config/navigation.constants';
import { IDiplomes } from '../diplomes.model';
import { DiplomesService } from '../service/diplomes.service';

@Component({
  templateUrl: './diplomes-delete-dialog.component.html',
  imports: [SharedModule, FormsModule],
})
export class DiplomesDeleteDialogComponent {
  diplomes?: IDiplomes;

  protected diplomesService = inject(DiplomesService);
  protected activeModal = inject(NgbActiveModal);

  cancel(): void {
    this.activeModal.dismiss();
  }

  confirmDelete(id: number): void {
    this.diplomesService.delete(id).subscribe(() => {
      this.activeModal.close(ITEM_DELETED_EVENT);
    });
  }
}
