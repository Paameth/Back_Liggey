package m2gdil.ugb.sat.service.mapper;

import m2gdil.ugb.sat.domain.AutresRessources;
import m2gdil.ugb.sat.domain.Candidat;
import m2gdil.ugb.sat.service.dto.AutresRessourcesDTO;
import m2gdil.ugb.sat.service.dto.CandidatDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link AutresRessources} and its DTO {@link AutresRessourcesDTO}.
 */
@Mapper(componentModel = "spring")
public interface AutresRessourcesMapper extends EntityMapper<AutresRessourcesDTO, AutresRessources> {
    @Mapping(target = "candidat", source = "candidat", qualifiedByName = "candidatId")
    AutresRessourcesDTO toDto(AutresRessources s);

    @Named("candidatId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    CandidatDTO toDtoCandidatId(Candidat candidat);
}
