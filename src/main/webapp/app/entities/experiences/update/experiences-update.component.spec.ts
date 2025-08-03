import { ComponentFixture, TestBed } from '@angular/core/testing';
import { HttpResponse, provideHttpClient } from '@angular/common/http';
import { FormBuilder } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';
import { Subject, from, of } from 'rxjs';

import { ICandidat } from 'app/entities/candidat/candidat.model';
import { CandidatService } from 'app/entities/candidat/service/candidat.service';
import { ExperiencesService } from '../service/experiences.service';
import { IExperiences } from '../experiences.model';
import { ExperiencesFormService } from './experiences-form.service';

import { ExperiencesUpdateComponent } from './experiences-update.component';

describe('Experiences Management Update Component', () => {
  let comp: ExperiencesUpdateComponent;
  let fixture: ComponentFixture<ExperiencesUpdateComponent>;
  let activatedRoute: ActivatedRoute;
  let experiencesFormService: ExperiencesFormService;
  let experiencesService: ExperiencesService;
  let candidatService: CandidatService;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [ExperiencesUpdateComponent],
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
      .overrideTemplate(ExperiencesUpdateComponent, '')
      .compileComponents();

    fixture = TestBed.createComponent(ExperiencesUpdateComponent);
    activatedRoute = TestBed.inject(ActivatedRoute);
    experiencesFormService = TestBed.inject(ExperiencesFormService);
    experiencesService = TestBed.inject(ExperiencesService);
    candidatService = TestBed.inject(CandidatService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should call Candidat query and add missing value', () => {
      const experiences: IExperiences = { id: 29834 };
      const candidat: ICandidat = { id: 29649 };
      experiences.candidat = candidat;

      const candidatCollection: ICandidat[] = [{ id: 29649 }];
      jest.spyOn(candidatService, 'query').mockReturnValue(of(new HttpResponse({ body: candidatCollection })));
      const additionalCandidats = [candidat];
      const expectedCollection: ICandidat[] = [...additionalCandidats, ...candidatCollection];
      jest.spyOn(candidatService, 'addCandidatToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ experiences });
      comp.ngOnInit();

      expect(candidatService.query).toHaveBeenCalled();
      expect(candidatService.addCandidatToCollectionIfMissing).toHaveBeenCalledWith(
        candidatCollection,
        ...additionalCandidats.map(expect.objectContaining),
      );
      expect(comp.candidatsSharedCollection).toEqual(expectedCollection);
    });

    it('should update editForm', () => {
      const experiences: IExperiences = { id: 29834 };
      const candidat: ICandidat = { id: 29649 };
      experiences.candidat = candidat;

      activatedRoute.data = of({ experiences });
      comp.ngOnInit();

      expect(comp.candidatsSharedCollection).toContainEqual(candidat);
      expect(comp.experiences).toEqual(experiences);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IExperiences>>();
      const experiences = { id: 16008 };
      jest.spyOn(experiencesFormService, 'getExperiences').mockReturnValue(experiences);
      jest.spyOn(experiencesService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ experiences });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: experiences }));
      saveSubject.complete();

      // THEN
      expect(experiencesFormService.getExperiences).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(experiencesService.update).toHaveBeenCalledWith(expect.objectContaining(experiences));
      expect(comp.isSaving).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IExperiences>>();
      const experiences = { id: 16008 };
      jest.spyOn(experiencesFormService, 'getExperiences').mockReturnValue({ id: null });
      jest.spyOn(experiencesService, 'create').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ experiences: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: experiences }));
      saveSubject.complete();

      // THEN
      expect(experiencesFormService.getExperiences).toHaveBeenCalled();
      expect(experiencesService.create).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IExperiences>>();
      const experiences = { id: 16008 };
      jest.spyOn(experiencesService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ experiences });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(experiencesService.update).toHaveBeenCalled();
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
