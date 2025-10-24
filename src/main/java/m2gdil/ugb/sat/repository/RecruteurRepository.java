package m2gdil.ugb.sat.repository;

import m2gdil.ugb.sat.domain.Candidat;
import m2gdil.ugb.sat.domain.Candidat;
import m2gdil.ugb.sat.domain.Recruteur;
import m2gdil.ugb.sat.domain.UserProfile;

import java.util.Optional;

import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the Recruteur entity.
 */
@SuppressWarnings("unused")
@Repository
public interface RecruteurRepository extends JpaRepository<Recruteur, Long> {
    @Query("SELECT r FROM Recruteur r JOIN r.user up JOIN up.user u WHERE u.login = :login")
    Optional<Recruteur> findByUserLogin(@Param("login") String login);
    Optional<Recruteur> findOneByUserId(Long userId);
    Optional<Recruteur> findByUser(UserProfile userProfile);
}

