import { ComponentFixture, TestBed } from '@angular/core/testing';
import { provideRouter, withComponentInputBinding } from '@angular/router';
import { RouterTestingHarness } from '@angular/router/testing';
import { of } from 'rxjs';

import { CompetencesDetailComponent } from './competences-detail.component';

describe('Competences Management Detail Component', () => {
  let comp: CompetencesDetailComponent;
  let fixture: ComponentFixture<CompetencesDetailComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [CompetencesDetailComponent],
      providers: [
        provideRouter(
          [
            {
              path: '**',
              loadComponent: () => import('./competences-detail.component').then(m => m.CompetencesDetailComponent),
              resolve: { competences: () => of({ id: 14304 }) },
            },
          ],
          withComponentInputBinding(),
        ),
      ],
    })
      .overrideTemplate(CompetencesDetailComponent, '')
      .compileComponents();
  });

  beforeEach(() => {
    fixture = TestBed.createComponent(CompetencesDetailComponent);
    comp = fixture.componentInstance;
  });

  describe('OnInit', () => {
    it('should load competences on init', async () => {
      const harness = await RouterTestingHarness.create();
      const instance = await harness.navigateByUrl('/', CompetencesDetailComponent);

      // THEN
      expect(instance.competences()).toEqual(expect.objectContaining({ id: 14304 }));
    });
  });

  describe('PreviousState', () => {
    it('should navigate to previous state', () => {
      jest.spyOn(window.history, 'back');
      comp.previousState();
      expect(window.history.back).toHaveBeenCalled();
    });
  });
});
