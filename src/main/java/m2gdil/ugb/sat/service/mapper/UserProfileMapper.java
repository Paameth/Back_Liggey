package m2gdil.ugb.sat.service.mapper;

import m2gdil.ugb.sat.domain.User;
import m2gdil.ugb.sat.domain.UserProfile;
import m2gdil.ugb.sat.service.dto.UserDTO;
import m2gdil.ugb.sat.service.dto.UserProfileDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link UserProfile} and its DTO {@link UserProfileDTO}.
 */
@Mapper(componentModel = "spring")
public interface UserProfileMapper extends EntityMapper<UserProfileDTO, UserProfile> {
    @Mapping(target = "user", source = "user", qualifiedByName = "userId")
    UserProfileDTO toDto(UserProfile s);

    @Named("userId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    UserDTO toDtoUserId(User user);
}
