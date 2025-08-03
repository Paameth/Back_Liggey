package m2gdil.ugb.sat.repository;

import m2gdil.ugb.sat.domain.AutresRessources;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the AutresRessources entity.
 */
@SuppressWarnings("unused")
@Repository
public interface AutresRessourcesRepository extends JpaRepository<AutresRessources, Long> {}
