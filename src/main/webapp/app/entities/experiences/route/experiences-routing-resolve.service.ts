import { inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRouteSnapshot, Router } from '@angular/router';
import { EMPTY, Observable, of } from 'rxjs';
import { mergeMap } from 'rxjs/operators';

import { IExperiences } from '../experiences.model';
import { ExperiencesService } from '../service/experiences.service';

const experiencesResolve = (route: ActivatedRouteSnapshot): Observable<null | IExperiences> => {
  const id = route.params.id;
  if (id) {
    return inject(ExperiencesService)
      .find(id)
      .pipe(
        mergeMap((experiences: HttpResponse<IExperiences>) => {
          if (experiences.body) {
            return of(experiences.body);
          }
          inject(Router).navigate(['404']);
          return EMPTY;
        }),
      );
  }
  return of(null);
};

export default experiencesResolve;
