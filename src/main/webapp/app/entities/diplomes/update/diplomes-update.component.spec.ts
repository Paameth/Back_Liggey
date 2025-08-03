import { ComponentFixture, TestBed } from '@angular/core/testing';
import { HttpResponse, provideHttpClient } from '@angular/common/http';
import { FormBuilder } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';
import { Subject, from, of } from 'rxjs';

import { ICandidat } from 'app/entities/candidat/candidat.model';
import { CandidatService } from 'app/entities/candidat/service/candidat.service';
import { DiplomesService } from '../service/diplomes.service';
import { IDiplomes } from '../diplomes.model';
import { DiplomesFormService } from './diplomes-form.service';

import { DiplomesUpdateComponent } from './diplomes-update.component';

describe('Diplomes Management Update Component', () => {
  let comp: DiplomesUpdateComponent;
  let fixture: ComponentFixture<DiplomesUpdateComponent>;
  let activatedRoute: ActivatedRoute;
  let diplomesFormService: DiplomesFormService;
  let diplomesService: DiplomesService;
  let candidatService: CandidatService;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [DiplomesUpdateComponent],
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
      .overrideTemplate(DiplomesUpdateComponent, '')
      .compileComponents();

    fixture = TestBed.createComponent(DiplomesUpdateComponent);
    activatedRoute = TestBed.inject(ActivatedRoute);
    diplomesFormService = TestBed.inject(DiplomesFormService);
    diplomesService = TestBed.inject(DiplomesService);
    candidatService = TestBed.inject(CandidatService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should call Candidat query and add missing value', () => {
      const diplomes: IDiplomes = { id: 14164 };
      const candidat: ICandidat = { id: 29649 };
      diplomes.candidat = candidat;

      const candidatCollection: ICandidat[] = [{ id: 29649 }];
      jest.spyOn(candidatService, 'query').mockReturnValue(of(new HttpResponse({ body: candidatCollection })));
      const additionalCandidats = [candidat];
      const expectedCollection: ICandidat[] = [...additionalCandidats, ...candidatCollection];
      jest.spyOn(candidatService, 'addCandidatToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ diplomes });
      comp.ngOnInit();

      expect(candidatService.query).toHaveBeenCalled();
      expect(candidatService.addCandidatToCollectionIfMissing).toHaveBeenCalledWith(
        candidatCollection,
        ...additionalCandidats.map(expect.objectContaining),
      );
      expect(comp.candidatsSharedCollection).toEqual(expectedCollection);
    });

    it('should update editForm', () => {
      const diplomes: IDiplomes = { id: 14164 };
      const candidat: ICandidat = { id: 29649 };
      diplomes.candidat = candidat;

      activatedRoute.data = of({ diplomes });
      comp.ngOnInit();

      expect(comp.candidatsSharedCollection).toContainEqual(candidat);
      expect(comp.diplomes).toEqual(diplomes);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IDiplomes>>();
      const diplomes = { id: 26590 };
      jest.spyOn(diplomesFormService, 'getDiplomes').mockReturnValue(diplomes);
      jest.spyOn(diplomesService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ diplomes });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: diplomes }));
      saveSubject.complete();

      // THEN
      expect(diplomesFormService.getDiplomes).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(diplomesService.update).toHaveBeenCalledWith(expect.objectContaining(diplomes));
      expect(comp.isSaving).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IDiplomes>>();
      const diplomes = { id: 26590 };
      jest.spyOn(diplomesFormService, 'getDiplomes').mockReturnValue({ id: null });
      jest.spyOn(diplomesService, 'create').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ diplomes: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: diplomes }));
      saveSubject.complete();

      // THEN
      expect(diplomesFormService.getDiplomes).toHaveBeenCalled();
      expect(diplomesService.create).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IDiplomes>>();
      const diplomes = { id: 26590 };
      jest.spyOn(diplomesService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ diplomes });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(diplomesService.update).toHaveBeenCalled();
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
