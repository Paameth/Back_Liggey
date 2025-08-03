import { inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRouteSnapshot, Router } from '@angular/router';
import { EMPTY, Observable, of } from 'rxjs';
import { mergeMap } from 'rxjs/operators';

import { IAutresRessources } from '../autres-ressources.model';
import { AutresRessourcesService } from '../service/autres-ressources.service';

const autresRessourcesResolve = (route: ActivatedRouteSnapshot): Observable<null | IAutresRessources> => {
  const id = route.params.id;
  if (id) {
    return inject(AutresRessourcesService)
      .find(id)
      .pipe(
        mergeMap((autresRessources: HttpResponse<IAutresRessources>) => {
          if (autresRessources.body) {
            return of(autresRessources.body);
          }
          inject(Router).navigate(['404']);
          return EMPTY;
        }),
      );
  }
  return of(null);
};

export default autresRessourcesResolve;
