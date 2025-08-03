package m2gdil.ugb.sat.service.mapper;

import m2gdil.ugb.sat.domain.Candidat;
import m2gdil.ugb.sat.domain.Candidature;
import m2gdil.ugb.sat.domain.Offre;
import m2gdil.ugb.sat.service.dto.CandidatDTO;
import m2gdil.ugb.sat.service.dto.CandidatureDTO;
import m2gdil.ugb.sat.service.dto.OffreDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Candidature} and its DTO {@link CandidatureDTO}.
 */
@Mapper(componentModel = "spring")
public interface CandidatureMapper extends EntityMapper<CandidatureDTO, Candidature> {
    @Mapping(target = "offre", source = "offre", qualifiedByName = "offreId")
    @Mapping(target = "candidat", source = "candidat", qualifiedByName = "candidatId")
    CandidatureDTO toDto(Candidature s);

    @Named("offreId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    OffreDTO toDtoOffreId(Offre offre);

    @Named("candidatId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    CandidatDTO toDtoCandidatId(Candidat candidat);
}
