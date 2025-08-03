import { Component, input } from '@angular/core';
import { RouterModule } from '@angular/router';

import SharedModule from 'app/shared/shared.module';
import { IAutresRessources } from '../autres-ressources.model';

@Component({
  selector: 'jhi-autres-ressources-detail',
  templateUrl: './autres-ressources-detail.component.html',
  imports: [SharedModule, RouterModule],
})
export class AutresRessourcesDetailComponent {
  autresRessources = input<IAutresRessources | null>(null);

  previousState(): void {
    window.history.back();
  }
}
