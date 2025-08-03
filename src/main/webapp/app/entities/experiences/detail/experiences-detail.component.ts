import { Component, input } from '@angular/core';
import { RouterModule } from '@angular/router';

import SharedModule from 'app/shared/shared.module';
import { IExperiences } from '../experiences.model';

@Component({
  selector: 'jhi-experiences-detail',
  templateUrl: './experiences-detail.component.html',
  imports: [SharedModule, RouterModule],
})
export class ExperiencesDetailComponent {
  experiences = input<IExperiences | null>(null);

  previousState(): void {
    window.history.back();
  }
}
