package m2gdil.ugb.sat.service.mapper;

import m2gdil.ugb.sat.domain.Offre;
import m2gdil.ugb.sat.domain.Recruteur;
import m2gdil.ugb.sat.service.dto.OffreDTO;
import m2gdil.ugb.sat.service.dto.RecruteurDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Offre} and its DTO {@link OffreDTO}.
 */
@Mapper(componentModel = "spring")
public interface OffreMapper extends EntityMapper<OffreDTO, Offre> {
    @Mapping(target = "recruteur", source = "recruteur", qualifiedByName = "recruteurId")
    OffreDTO toDto(Offre s);

    @Named("recruteurId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    RecruteurDTO toDtoRecruteurId(Recruteur recruteur);
}
