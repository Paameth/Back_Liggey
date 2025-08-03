import { Component, inject } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { NgbActiveModal } from '@ng-bootstrap/ng-bootstrap';

import SharedModule from 'app/shared/shared.module';
import { ITEM_DELETED_EVENT } from 'app/config/navigation.constants';
import { IAutresRessources } from '../autres-ressources.model';
import { AutresRessourcesService } from '../service/autres-ressources.service';

@Component({
  templateUrl: './autres-ressources-delete-dialog.component.html',
  imports: [SharedModule, FormsModule],
})
export class AutresRessourcesDeleteDialogComponent {
  autresRessources?: IAutresRessources;

  protected autresRessourcesService = inject(AutresRessourcesService);
  protected activeModal = inject(NgbActiveModal);

  cancel(): void {
    this.activeModal.dismiss();
  }

  confirmDelete(id: number): void {
    this.autresRessourcesService.delete(id).subscribe(() => {
      this.activeModal.close(ITEM_DELETED_EVENT);
    });
  }
}
