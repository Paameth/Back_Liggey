import { Injectable, inject } from '@angular/core';
import { HttpClient, HttpResponse } from '@angular/common/http';
import { Observable } from 'rxjs';

import { isPresent } from 'app/core/util/operators';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { IExperiences, NewExperiences } from '../experiences.model';

export type PartialUpdateExperiences = Partial<IExperiences> & Pick<IExperiences, 'id'>;

export type EntityResponseType = HttpResponse<IExperiences>;
export type EntityArrayResponseType = HttpResponse<IExperiences[]>;

@Injectable({ providedIn: 'root' })
export class ExperiencesService {
  protected readonly http = inject(HttpClient);
  protected readonly applicationConfigService = inject(ApplicationConfigService);

  protected resourceUrl = this.applicationConfigService.getEndpointFor('api/experiences');

  create(experiences: NewExperiences): Observable<EntityResponseType> {
    return this.http.post<IExperiences>(this.resourceUrl, experiences, { observe: 'response' });
  }

  update(experiences: IExperiences): Observable<EntityResponseType> {
    return this.http.put<IExperiences>(`${this.resourceUrl}/${this.getExperiencesIdentifier(experiences)}`, experiences, {
      observe: 'response',
    });
  }

  partialUpdate(experiences: PartialUpdateExperiences): Observable<EntityResponseType> {
    return this.http.patch<IExperiences>(`${this.resourceUrl}/${this.getExperiencesIdentifier(experiences)}`, experiences, {
      observe: 'response',
    });
  }

  find(id: number): Observable<EntityResponseType> {
    return this.http.get<IExperiences>(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  query(req?: any): Observable<EntityArrayResponseType> {
    const options = createRequestOption(req);
    return this.http.get<IExperiences[]>(this.resourceUrl, { params: options, observe: 'response' });
  }

  delete(id: number): Observable<HttpResponse<{}>> {
    return this.http.delete(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  getExperiencesIdentifier(experiences: Pick<IExperiences, 'id'>): number {
    return experiences.id;
  }

  compareExperiences(o1: Pick<IExperiences, 'id'> | null, o2: Pick<IExperiences, 'id'> | null): boolean {
    return o1 && o2 ? this.getExperiencesIdentifier(o1) === this.getExperiencesIdentifier(o2) : o1 === o2;
  }

  addExperiencesToCollectionIfMissing<Type extends Pick<IExperiences, 'id'>>(
    experiencesCollection: Type[],
    ...experiencesToCheck: (Type | null | undefined)[]
  ): Type[] {
    const experiences: Type[] = experiencesToCheck.filter(isPresent);
    if (experiences.length > 0) {
      const experiencesCollectionIdentifiers = experiencesCollection.map(experiencesItem => this.getExperiencesIdentifier(experiencesItem));
      const experiencesToAdd = experiences.filter(experiencesItem => {
        const experiencesIdentifier = this.getExperiencesIdentifier(experiencesItem);
        if (experiencesCollectionIdentifiers.includes(experiencesIdentifier)) {
          return false;
        }
        experiencesCollectionIdentifiers.push(experiencesIdentifier);
        return true;
      });
      return [...experiencesToAdd, ...experiencesCollection];
    }
    return experiencesCollection;
  }
}
