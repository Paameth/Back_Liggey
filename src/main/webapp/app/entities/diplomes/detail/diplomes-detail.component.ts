import { Component, input } from '@angular/core';
import { RouterModule } from '@angular/router';

import SharedModule from 'app/shared/shared.module';
import { FormatMediumDatetimePipe } from 'app/shared/date';
import { IDiplomes } from '../diplomes.model';

@Component({
  selector: 'jhi-diplomes-detail',
  templateUrl: './diplomes-detail.component.html',
  imports: [SharedModule, RouterModule, FormatMediumDatetimePipe],
})
export class DiplomesDetailComponent {
  diplomes = input<IDiplomes | null>(null);

  previousState(): void {
    window.history.back();
  }
}
