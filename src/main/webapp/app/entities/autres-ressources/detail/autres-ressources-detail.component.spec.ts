import { ComponentFixture, TestBed } from '@angular/core/testing';
import { provideRouter, withComponentInputBinding } from '@angular/router';
import { RouterTestingHarness } from '@angular/router/testing';
import { of } from 'rxjs';

import { AutresRessourcesDetailComponent } from './autres-ressources-detail.component';

describe('AutresRessources Management Detail Component', () => {
  let comp: AutresRessourcesDetailComponent;
  let fixture: ComponentFixture<AutresRessourcesDetailComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [AutresRessourcesDetailComponent],
      providers: [
        provideRouter(
          [
            {
              path: '**',
              loadComponent: () => import('./autres-ressources-detail.component').then(m => m.AutresRessourcesDetailComponent),
              resolve: { autresRessources: () => of({ id: 7636 }) },
            },
          ],
          withComponentInputBinding(),
        ),
      ],
    })
      .overrideTemplate(AutresRessourcesDetailComponent, '')
      .compileComponents();
  });

  beforeEach(() => {
    fixture = TestBed.createComponent(AutresRessourcesDetailComponent);
    comp = fixture.componentInstance;
  });

  describe('OnInit', () => {
    it('should load autresRessources on init', async () => {
      const harness = await RouterTestingHarness.create();
      const instance = await harness.navigateByUrl('/', AutresRessourcesDetailComponent);

      // THEN
      expect(instance.autresRessources()).toEqual(expect.objectContaining({ id: 7636 }));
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
