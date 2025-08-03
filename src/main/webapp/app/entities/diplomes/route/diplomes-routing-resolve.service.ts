import { inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRouteSnapshot, Router } from '@angular/router';
import { EMPTY, Observable, of } from 'rxjs';
import { mergeMap } from 'rxjs/operators';

import { IDiplomes } from '../diplomes.model';
import { DiplomesService } from '../service/diplomes.service';

const diplomesResolve = (route: ActivatedRouteSnapshot): Observable<null | IDiplomes> => {
  const id = route.params.id;
  if (id) {
    return inject(DiplomesService)
      .find(id)
      .pipe(
        mergeMap((diplomes: HttpResponse<IDiplomes>) => {
          if (diplomes.body) {
            return of(diplomes.body);
          }
          inject(Router).navigate(['404']);
          return EMPTY;
        }),
      );
  }
  return of(null);
};

export default diplomesResolve;
