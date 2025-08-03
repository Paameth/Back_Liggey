import { Injectable, inject } from '@angular/core';
import { HttpClient, HttpResponse } from '@angular/common/http';
import { Observable } from 'rxjs';

import { isPresent } from 'app/core/util/operators';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { ICompetences, NewCompetences } from '../competences.model';

export type PartialUpdateCompetences = Partial<ICompetences> & Pick<ICompetences, 'id'>;

export type EntityResponseType = HttpResponse<ICompetences>;
export type EntityArrayResponseType = HttpResponse<ICompetences[]>;

@Injectable({ providedIn: 'root' })
export class CompetencesService {
  protected readonly http = inject(HttpClient);
  protected readonly applicationConfigService = inject(ApplicationConfigService);

  protected resourceUrl = this.applicationConfigService.getEndpointFor('api/competences');

  create(competences: NewCompetences): Observable<EntityResponseType> {
    return this.http.post<ICompetences>(this.resourceUrl, competences, { observe: 'response' });
  }

  update(competences: ICompetences): Observable<EntityResponseType> {
    return this.http.put<ICompetences>(`${this.resourceUrl}/${this.getCompetencesIdentifier(competences)}`, competences, {
      observe: 'response',
    });
  }

  partialUpdate(competences: PartialUpdateCompetences): Observable<EntityResponseType> {
    return this.http.patch<ICompetences>(`${this.resourceUrl}/${this.getCompetencesIdentifier(competences)}`, competences, {
      observe: 'response',
    });
  }

  find(id: number): Observable<EntityResponseType> {
    return this.http.get<ICompetences>(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  query(req?: any): Observable<EntityArrayResponseType> {
    const options = createRequestOption(req);
    return this.http.get<ICompetences[]>(this.resourceUrl, { params: options, observe: 'response' });
  }

  delete(id: number): Observable<HttpResponse<{}>> {
    return this.http.delete(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  getCompetencesIdentifier(competences: Pick<ICompetences, 'id'>): number {
    return competences.id;
  }

  compareCompetences(o1: Pick<ICompetences, 'id'> | null, o2: Pick<ICompetences, 'id'> | null): boolean {
    return o1 && o2 ? this.getCompetencesIdentifier(o1) === this.getCompetencesIdentifier(o2) : o1 === o2;
  }

  addCompetencesToCollectionIfMissing<Type extends Pick<ICompetences, 'id'>>(
    competencesCollection: Type[],
    ...competencesToCheck: (Type | null | undefined)[]
  ): Type[] {
    const competences: Type[] = competencesToCheck.filter(isPresent);
    if (competences.length > 0) {
      const competencesCollectionIdentifiers = competencesCollection.map(competencesItem => this.getCompetencesIdentifier(competencesItem));
      const competencesToAdd = competences.filter(competencesItem => {
        const competencesIdentifier = this.getCompetencesIdentifier(competencesItem);
        if (competencesCollectionIdentifiers.includes(competencesIdentifier)) {
          return false;
        }
        competencesCollectionIdentifiers.push(competencesIdentifier);
        return true;
      });
      return [...competencesToAdd, ...competencesCollection];
    }
    return competencesCollection;
  }
}
