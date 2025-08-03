import { inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRouteSnapshot, Router } from '@angular/router';
import { EMPTY, Observable, of } from 'rxjs';
import { mergeMap } from 'rxjs/operators';

import { ICompetences } from '../competences.model';
import { CompetencesService } from '../service/competences.service';

const competencesResolve = (route: ActivatedRouteSnapshot): Observable<null | ICompetences> => {
  const id = route.params.id;
  if (id) {
    return inject(CompetencesService)
      .find(id)
      .pipe(
        mergeMap((competences: HttpResponse<ICompetences>) => {
          if (competences.body) {
            return of(competences.body);
          }
          inject(Router).navigate(['404']);
          return EMPTY;
        }),
      );
  }
  return of(null);
};

export default competencesResolve;
