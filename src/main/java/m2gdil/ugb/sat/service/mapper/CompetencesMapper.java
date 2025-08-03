package m2gdil.ugb.sat.service.mapper;

import m2gdil.ugb.sat.domain.Candidat;
import m2gdil.ugb.sat.domain.Competences;
import m2gdil.ugb.sat.service.dto.CandidatDTO;
import m2gdil.ugb.sat.service.dto.CompetencesDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Competences} and its DTO {@link CompetencesDTO}.
 */
@Mapper(componentModel = "spring")
public interface CompetencesMapper extends EntityMapper<CompetencesDTO, Competences> {
    @Mapping(target = "candidat", source = "candidat", qualifiedByName = "candidatId")
    CompetencesDTO toDto(Competences s);

    @Named("candidatId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    CandidatDTO toDtoCandidatId(Candidat candidat);
}
