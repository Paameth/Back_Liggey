package m2gdil.ugb.sat.repository;

import m2gdil.ugb.sat.domain.Experiences;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the Experiences entity.
 */
@SuppressWarnings("unused")
@Repository
public interface ExperiencesRepository extends JpaRepository<Experiences, Long> {}
