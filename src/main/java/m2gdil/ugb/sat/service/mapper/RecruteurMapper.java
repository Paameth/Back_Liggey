package m2gdil.ugb.sat.service.mapper;

import m2gdil.ugb.sat.domain.Recruteur;
import m2gdil.ugb.sat.domain.UserProfile;
import m2gdil.ugb.sat.service.dto.RecruteurDTO;
import m2gdil.ugb.sat.service.dto.UserProfileDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Recruteur} and its DTO {@link RecruteurDTO}.
 */
@Mapper(componentModel = "spring")
public interface RecruteurMapper extends EntityMapper<RecruteurDTO, Recruteur> {
    @Mapping(target = "user", source = "user", qualifiedByName = "userProfileId")
    RecruteurDTO toDto(Recruteur s);

    @Named("userProfileId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    UserProfileDTO toDtoUserProfileId(UserProfile userProfile);
}
