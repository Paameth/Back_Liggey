import { Component, input } from '@angular/core';
import { RouterModule } from '@angular/router';

import SharedModule from 'app/shared/shared.module';
import { ICompetences } from '../competences.model';

@Component({
  selector: 'jhi-competences-detail',
  templateUrl: './competences-detail.component.html',
  imports: [SharedModule, RouterModule],
})
export class CompetencesDetailComponent {
  competences = input<ICompetences | null>(null);

  previousState(): void {
    window.history.back();
  }
}
