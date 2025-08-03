import { Injectable, inject } from '@angular/core';
import { HttpClient, HttpResponse } from '@angular/common/http';
import { Observable } from 'rxjs';

import { isPresent } from 'app/core/util/operators';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { IAutresRessources, NewAutresRessources } from '../autres-ressources.model';

export type PartialUpdateAutresRessources = Partial<IAutresRessources> & Pick<IAutresRessources, 'id'>;

export type EntityResponseType = HttpResponse<IAutresRessources>;
export type EntityArrayResponseType = HttpResponse<IAutresRessources[]>;

@Injectable({ providedIn: 'root' })
export class AutresRessourcesService {
  protected readonly http = inject(HttpClient);
  protected readonly applicationConfigService = inject(ApplicationConfigService);

  protected resourceUrl = this.applicationConfigService.getEndpointFor('api/autres-ressources');

  create(autresRessources: NewAutresRessources): Observable<EntityResponseType> {
    return this.http.post<IAutresRessources>(this.resourceUrl, autresRessources, { observe: 'response' });
  }

  update(autresRessources: IAutresRessources): Observable<EntityResponseType> {
    return this.http.put<IAutresRessources>(
      `${this.resourceUrl}/${this.getAutresRessourcesIdentifier(autresRessources)}`,
      autresRessources,
      { observe: 'response' },
    );
  }

  partialUpdate(autresRessources: PartialUpdateAutresRessources): Observable<EntityResponseType> {
    return this.http.patch<IAutresRessources>(
      `${this.resourceUrl}/${this.getAutresRessourcesIdentifier(autresRessources)}`,
      autresRessources,
      { observe: 'response' },
    );
  }

  find(id: number): Observable<EntityResponseType> {
    return this.http.get<IAutresRessources>(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  query(req?: any): Observable<EntityArrayResponseType> {
    const options = createRequestOption(req);
    return this.http.get<IAutresRessources[]>(this.resourceUrl, { params: options, observe: 'response' });
  }

  delete(id: number): Observable<HttpResponse<{}>> {
    return this.http.delete(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  getAutresRessourcesIdentifier(autresRessources: Pick<IAutresRessources, 'id'>): number {
    return autresRessources.id;
  }

  compareAutresRessources(o1: Pick<IAutresRessources, 'id'> | null, o2: Pick<IAutresRessources, 'id'> | null): boolean {
    return o1 && o2 ? this.getAutresRessourcesIdentifier(o1) === this.getAutresRessourcesIdentifier(o2) : o1 === o2;
  }

  addAutresRessourcesToCollectionIfMissing<Type extends Pick<IAutresRessources, 'id'>>(
    autresRessourcesCollection: Type[],
    ...autresRessourcesToCheck: (Type | null | undefined)[]
  ): Type[] {
    const autresRessources: Type[] = autresRessourcesToCheck.filter(isPresent);
    if (autresRessources.length > 0) {
      const autresRessourcesCollectionIdentifiers = autresRessourcesCollection.map(autresRessourcesItem =>
        this.getAutresRessourcesIdentifier(autresRessourcesItem),
      );
      const autresRessourcesToAdd = autresRessources.filter(autresRessourcesItem => {
        const autresRessourcesIdentifier = this.getAutresRessourcesIdentifier(autresRessourcesItem);
        if (autresRessourcesCollectionIdentifiers.includes(autresRessourcesIdentifier)) {
          return false;
        }
        autresRessourcesCollectionIdentifiers.push(autresRessourcesIdentifier);
        return true;
      });
      return [...autresRessourcesToAdd, ...autresRessourcesCollection];
    }
    return autresRessourcesCollection;
  }
}
