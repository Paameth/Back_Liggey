import { ComponentFixture, TestBed } from '@angular/core/testing';
import { provideRouter, withComponentInputBinding } from '@angular/router';
import { RouterTestingHarness } from '@angular/router/testing';
import { of } from 'rxjs';

import { DiplomesDetailComponent } from './diplomes-detail.component';

describe('Diplomes Management Detail Component', () => {
  let comp: DiplomesDetailComponent;
  let fixture: ComponentFixture<DiplomesDetailComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [DiplomesDetailComponent],
      providers: [
        provideRouter(
          [
            {
              path: '**',
              loadComponent: () => import('./diplomes-detail.component').then(m => m.DiplomesDetailComponent),
              resolve: { diplomes: () => of({ id: 26590 }) },
            },
          ],
          withComponentInputBinding(),
        ),
      ],
    })
      .overrideTemplate(DiplomesDetailComponent, '')
      .compileComponents();
  });

  beforeEach(() => {
    fixture = TestBed.createComponent(DiplomesDetailComponent);
    comp = fixture.componentInstance;
  });

  describe('OnInit', () => {
    it('should load diplomes on init', async () => {
      const harness = await RouterTestingHarness.create();
      const instance = await harness.navigateByUrl('/', DiplomesDetailComponent);

      // THEN
      expect(instance.diplomes()).toEqual(expect.objectContaining({ id: 26590 }));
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
