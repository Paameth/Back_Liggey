package m2gdil.ugb.sat.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import m2gdil.ugb.sat.domain.User;
import m2gdil.ugb.sat.domain.UserProfile;

/**
 * Spring Data JPA repository for the UserProfile entity.
 */
@SuppressWarnings("unused")
@Repository
public interface UserProfileRepository extends JpaRepository<UserProfile, Long> {
    // Méthode pour récupérer un UserProfile à partir d’un User
    Optional<UserProfile> findByUser(User user);
    Optional<UserProfile> findOneByUserId(Long userId);
}
