import { ComponentFixture, TestBed } from '@angular/core/testing';
import { HttpResponse, provideHttpClient } from '@angular/common/http';
import { FormBuilder } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';
import { Subject, from, of } from 'rxjs';

import { ICandidat } from 'app/entities/candidat/candidat.model';
import { CandidatService } from 'app/entities/candidat/service/candidat.service';
import { CompetencesService } from '../service/competences.service';
import { ICompetences } from '../competences.model';
import { CompetencesFormService } from './competences-form.service';

import { CompetencesUpdateComponent } from './competences-update.component';

describe('Competences Management Update Component', () => {
  let comp: CompetencesUpdateComponent;
  let fixture: ComponentFixture<CompetencesUpdateComponent>;
  let activatedRoute: ActivatedRoute;
  let competencesFormService: CompetencesFormService;
  let competencesService: CompetencesService;
  let candidatService: CandidatService;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [CompetencesUpdateComponent],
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
      .overrideTemplate(CompetencesUpdateComponent, '')
      .compileComponents();

    fixture = TestBed.createComponent(CompetencesUpdateComponent);
    activatedRoute = TestBed.inject(ActivatedRoute);
    competencesFormService = TestBed.inject(CompetencesFormService);
    competencesService = TestBed.inject(CompetencesService);
    candidatService = TestBed.inject(CandidatService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should call Candidat query and add missing value', () => {
      const competences: ICompetences = { id: 6962 };
      const candidat: ICandidat = { id: 29649 };
      competences.candidat = candidat;

      const candidatCollection: ICandidat[] = [{ id: 29649 }];
      jest.spyOn(candidatService, 'query').mockReturnValue(of(new HttpResponse({ body: candidatCollection })));
      const additionalCandidats = [candidat];
      const expectedCollection: ICandidat[] = [...additionalCandidats, ...candidatCollection];
      jest.spyOn(candidatService, 'addCandidatToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ competences });
      comp.ngOnInit();

      expect(candidatService.query).toHaveBeenCalled();
      expect(candidatService.addCandidatToCollectionIfMissing).toHaveBeenCalledWith(
        candidatCollection,
        ...additionalCandidats.map(expect.objectContaining),
      );
      expect(comp.candidatsSharedCollection).toEqual(expectedCollection);
    });

    it('should update editForm', () => {
      const competences: ICompetences = { id: 6962 };
      const candidat: ICandidat = { id: 29649 };
      competences.candidat = candidat;

      activatedRoute.data = of({ competences });
      comp.ngOnInit();

      expect(comp.candidatsSharedCollection).toContainEqual(candidat);
      expect(comp.competences).toEqual(competences);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<ICompetences>>();
      const competences = { id: 14304 };
      jest.spyOn(competencesFormService, 'getCompetences').mockReturnValue(competences);
      jest.spyOn(competencesService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ competences });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: competences }));
      saveSubject.complete();

      // THEN
      expect(competencesFormService.getCompetences).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(competencesService.update).toHaveBeenCalledWith(expect.objectContaining(competences));
      expect(comp.isSaving).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<ICompetences>>();
      const competences = { id: 14304 };
      jest.spyOn(competencesFormService, 'getCompetences').mockReturnValue({ id: null });
      jest.spyOn(competencesService, 'create').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ competences: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: competences }));
      saveSubject.complete();

      // THEN
      expect(competencesFormService.getCompetences).toHaveBeenCalled();
      expect(competencesService.create).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<ICompetences>>();
      const competences = { id: 14304 };
      jest.spyOn(competencesService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ competences });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(competencesService.update).toHaveBeenCalled();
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
