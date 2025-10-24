package m2gdil.ugb.sat.repository;

import m2gdil.ugb.sat.domain.Candidat;
import m2gdil.ugb.sat.domain.User;
import m2gdil.ugb.sat.domain.UserProfile;

import java.util.Optional;

import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the Candidat entity.
 */
@SuppressWarnings("unused")
@Repository
public interface CandidatRepository extends JpaRepository<Candidat, Long> {
    @Query("SELECT c FROM Candidat c JOIN c.user up JOIN up.user u WHERE u.login = :login")
    Optional<Candidat> findByUserLogin(@Param("login") String login);
    Optional<Candidat> findOneByUserId(Long userId);
    

    Optional<Candidat> findByUser(UserProfile userProfile);
}
