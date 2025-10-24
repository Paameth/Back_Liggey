package m2gdil.ugb.sat.repository;

import m2gdil.ugb.sat.domain.Candidature;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;
import java.util.List;
import org.springframework.data.repository.query.Param;

/**
 * Spring Data JPA repository for the Candidature entity.
 */
@SuppressWarnings("unused")

@Repository
public interface CandidatureRepository extends JpaRepository<Candidature, Long> {

    @Query("SELECT c FROM Candidature c WHERE c.offre.recruteur.id = :recruteurId")
    List<Candidature> findByRecruteurId(@Param("recruteurId") Long recruteurId);
}

