package m2gdil.ugb.sat.repository;

import m2gdil.ugb.sat.domain.Competences;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the Competences entity.
 */
@SuppressWarnings("unused")
@Repository
public interface CompetencesRepository extends JpaRepository<Competences, Long> {}
