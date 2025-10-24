package m2gdil.ugb.sat.service.mapper;

import m2gdil.ugb.sat.domain.Candidat;
import m2gdil.ugb.sat.domain.Diplomes;
import m2gdil.ugb.sat.service.dto.CandidatDTO;
import m2gdil.ugb.sat.service.dto.DiplomesDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Diplomes} and its DTO {@link DiplomesDTO}.
 */
@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface DiplomesMapper extends EntityMapper<DiplomesDTO, Diplomes> {
    @Mapping(target = "candidat", source = "candidat", qualifiedByName = "candidatId")
    DiplomesDTO toDto(Diplomes s);

    @Named("candidatId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    CandidatDTO toDtoCandidatId(Candidat candidat);
}
