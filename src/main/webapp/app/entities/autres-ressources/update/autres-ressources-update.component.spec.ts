import { ComponentFixture, TestBed } from '@angular/core/testing';
import { HttpResponse, provideHttpClient } from '@angular/common/http';
import { FormBuilder } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';
import { Subject, from, of } from 'rxjs';

import { ICandidat } from 'app/entities/candidat/candidat.model';
import { CandidatService } from 'app/entities/candidat/service/candidat.service';
import { AutresRessourcesService } from '../service/autres-ressources.service';
import { IAutresRessources } from '../autres-ressources.model';
import { AutresRessourcesFormService } from './autres-ressources-form.service';

import { AutresRessourcesUpdateComponent } from './autres-ressources-update.component';

describe('AutresRessources Management Update Component', () => {
  let comp: AutresRessourcesUpdateComponent;
  let fixture: ComponentFixture<AutresRessourcesUpdateComponent>;
  let activatedRoute: ActivatedRoute;
  let autresRessourcesFormService: AutresRessourcesFormService;
  let autresRessourcesService: AutresRessourcesService;
  let candidatService: CandidatService;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [AutresRessourcesUpdateComponent],
      providers: [
        provideHttpClient(),
        FormBuilder,
        {
          provide: ActivatedRoute,
          useValue: {
            params: from([{}]),
          },
        },
      ],
    })
      .overrideTemplate(AutresRessourcesUpdateComponent, '')
      .compileComponents();

    fixture = TestBed.createComponent(AutresRessourcesUpdateComponent);
    activatedRoute = TestBed.inject(ActivatedRoute);
    autresRessourcesFormService = TestBed.inject(AutresRessourcesFormService);
    autresRessourcesService = TestBed.inject(AutresRessourcesService);
    candidatService = TestBed.inject(CandidatService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should call Candidat query and add missing value', () => {
      const autresRessources: IAutresRessources = { id: 13182 };
      const candidat: ICandidat = { id: 29649 };
      autresRessources.candidat = candidat;

      const candidatCollection: ICandidat[] = [{ id: 29649 }];
      jest.spyOn(candidatService, 'query').mockReturnValue(of(new HttpResponse({ body: candidatCollection })));
      const additionalCandidats = [candidat];
      const expectedCollection: ICandidat[] = [...additionalCandidats, ...candidatCollection];
      jest.spyOn(candidatService, 'addCandidatToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ autresRessources });
      comp.ngOnInit();

      expect(candidatService.query).toHaveBeenCalled();
      expect(candidatService.addCandidatToCollectionIfMissing).toHaveBeenCalledWith(
        candidatCollection,
        ...additionalCandidats.map(expect.objectContaining),
      );
      expect(comp.candidatsSharedCollection).toEqual(expectedCollection);
    });

    it('should update editForm', () => {
      const autresRessources: IAutresRessources = { id: 13182 };
      const candidat: ICandidat = { id: 29649 };
      autresRessources.candidat = candidat;

      activatedRoute.data = of({ autresRessources });
      comp.ngOnInit();

      expect(comp.candidatsSharedCollection).toContainEqual(candidat);
      expect(comp.autresRessources).toEqual(autresRessources);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IAutresRessources>>();
      const autresRessources = { id: 7636 };
      jest.spyOn(autresRessourcesFormService, 'getAutresRessources').mockReturnValue(autresRessources);
      jest.spyOn(autresRessourcesService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ autresRessources });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: autresRessources }));
      saveSubject.complete();

      // THEN
      expect(autresRessourcesFormService.getAutresRessources).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(autresRessourcesService.update).toHaveBeenCalledWith(expect.objectContaining(autresRessources));
      expect(comp.isSaving).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IAutresRessources>>();
      const autresRessources = { id: 7636 };
      jest.spyOn(autresRessourcesFormService, 'getAutresRessources').mockReturnValue({ id: null });
      jest.spyOn(autresRessourcesService, 'create').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ autresRessources: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: autresRessources }));
      saveSubject.complete();

      // THEN
      expect(autresRessourcesFormService.getAutresRessources).toHaveBeenCalled();
      expect(autresRessourcesService.create).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IAutresRessources>>();
      const autresRessources = { id: 7636 };
      jest.spyOn(autresRessourcesService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ autresRessources });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(autresRessourcesService.update).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).not.toHaveBeenCalled();
    });
  });

  describe('Compare relationships', () => {
    describe('compareCandidat', () => {
      it('should forward to candidatService', () => {
        const entity = { id: 29649 };
        const entity2 = { id: 17830 };
        jest.spyOn(candidatService, 'compareCandidat');
        comp.compareCandidat(entity, entity2);
        expect(candidatService.compareCandidat).toHaveBeenCalledWith(entity, entity2);
      });
    });
  });
});
