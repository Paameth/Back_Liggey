package m2gdil.ugb.sat.service.mapper;

import m2gdil.ugb.sat.domain.Candidat;
import m2gdil.ugb.sat.domain.Experiences;
import m2gdil.ugb.sat.service.dto.CandidatDTO;
import m2gdil.ugb.sat.service.dto.ExperiencesDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Experiences} and its DTO {@link ExperiencesDTO}.
 */
@Mapper(componentModel = "spring")
public interface ExperiencesMapper extends EntityMapper<ExperiencesDTO, Experiences> {
    @Mapping(target = "candidat", source = "candidat", qualifiedByName = "candidatId")
    ExperiencesDTO toDto(Experiences s);

    @Named("candidatId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    CandidatDTO toDtoCandidatId(Candidat candidat);
}
