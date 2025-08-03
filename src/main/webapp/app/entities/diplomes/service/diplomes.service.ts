import { Injectable, inject } from '@angular/core';
import { HttpClient, HttpResponse } from '@angular/common/http';
import { Observable, map } from 'rxjs';

import dayjs from 'dayjs/esm';

import { isPresent } from 'app/core/util/operators';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { IDiplomes, NewDiplomes } from '../diplomes.model';

export type PartialUpdateDiplomes = Partial<IDiplomes> & Pick<IDiplomes, 'id'>;

type RestOf<T extends IDiplomes | NewDiplomes> = Omit<T, 'dateDebut' | 'dateFin'> & {
  dateDebut?: string | null;
  dateFin?: string | null;
};

export type RestDiplomes = RestOf<IDiplomes>;

export type NewRestDiplomes = RestOf<NewDiplomes>;

export type PartialUpdateRestDiplomes = RestOf<PartialUpdateDiplomes>;

export type EntityResponseType = HttpResponse<IDiplomes>;
export type EntityArrayResponseType = HttpResponse<IDiplomes[]>;

@Injectable({ providedIn: 'root' })
export class DiplomesService {
  protected readonly http = inject(HttpClient);
  protected readonly applicationConfigService = inject(ApplicationConfigService);

  protected resourceUrl = this.applicationConfigService.getEndpointFor('api/diplomes');

  create(diplomes: NewDiplomes): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(diplomes);
    return this.http
      .post<RestDiplomes>(this.resourceUrl, copy, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  update(diplomes: IDiplomes): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(diplomes);
    return this.http
      .put<RestDiplomes>(`${this.resourceUrl}/${this.getDiplomesIdentifier(diplomes)}`, copy, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  partialUpdate(diplomes: PartialUpdateDiplomes): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(diplomes);
    return this.http
      .patch<RestDiplomes>(`${this.resourceUrl}/${this.getDiplomesIdentifier(diplomes)}`, copy, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  find(id: number): Observable<EntityResponseType> {
    return this.http
      .get<RestDiplomes>(`${this.resourceUrl}/${id}`, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  query(req?: any): Observable<EntityArrayResponseType> {
    const options = createRequestOption(req);
    return this.http
      .get<RestDiplomes[]>(this.resourceUrl, { params: options, observe: 'response' })
      .pipe(map(res => this.convertResponseArrayFromServer(res)));
  }

  delete(id: number): Observable<HttpResponse<{}>> {
    return this.http.delete(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  getDiplomesIdentifier(diplomes: Pick<IDiplomes, 'id'>): number {
    return diplomes.id;
  }

  compareDiplomes(o1: Pick<IDiplomes, 'id'> | null, o2: Pick<IDiplomes, 'id'> | null): boolean {
    return o1 && o2 ? this.getDiplomesIdentifier(o1) === this.getDiplomesIdentifier(o2) : o1 === o2;
  }

  addDiplomesToCollectionIfMissing<Type extends Pick<IDiplomes, 'id'>>(
    diplomesCollection: Type[],
    ...diplomesToCheck: (Type | null | undefined)[]
  ): Type[] {
    const diplomes: Type[] = diplomesToCheck.filter(isPresent);
    if (diplomes.length > 0) {
      const diplomesCollectionIdentifiers = diplomesCollection.map(diplomesItem => this.getDiplomesIdentifier(diplomesItem));
      const diplomesToAdd = diplomes.filter(diplomesItem => {
        const diplomesIdentifier = this.getDiplomesIdentifier(diplomesItem);
        if (diplomesCollectionIdentifiers.includes(diplomesIdentifier)) {
          return false;
        }
        diplomesCollectionIdentifiers.push(diplomesIdentifier);
        return true;
      });
      return [...diplomesToAdd, ...diplomesCollection];
    }
    return diplomesCollection;
  }

  protected convertDateFromClient<T extends IDiplomes | NewDiplomes | PartialUpdateDiplomes>(diplomes: T): RestOf<T> {
    return {
      ...diplomes,
      dateDebut: diplomes.dateDebut?.toJSON() ?? null,
      dateFin: diplomes.dateFin?.toJSON() ?? null,
    };
  }

  protected convertDateFromServer(restDiplomes: RestDiplomes): IDiplomes {
    return {
      ...restDiplomes,
      dateDebut: restDiplomes.dateDebut ? dayjs(restDiplomes.dateDebut) : undefined,
      dateFin: restDiplomes.dateFin ? dayjs(restDiplomes.dateFin) : undefined,
    };
  }

  protected convertResponseFromServer(res: HttpResponse<RestDiplomes>): HttpResponse<IDiplomes> {
    return res.clone({
      body: res.body ? this.convertDateFromServer(res.body) : null,
    });
  }

  protected convertResponseArrayFromServer(res: HttpResponse<RestDiplomes[]>): HttpResponse<IDiplomes[]> {
    return res.clone({
      body: res.body ? res.body.map(item => this.convertDateFromServer(item)) : null,
    });
  }
}
