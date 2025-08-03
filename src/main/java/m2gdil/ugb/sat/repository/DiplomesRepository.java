package m2gdil.ugb.sat.repository;

import m2gdil.ugb.sat.domain.Diplomes;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the Diplomes entity.
 */
@SuppressWarnings("unused")
@Repository
public interface DiplomesRepository extends JpaRepository<Diplomes, Long> {}
