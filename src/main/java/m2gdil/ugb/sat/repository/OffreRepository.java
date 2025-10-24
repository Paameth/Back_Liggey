package m2gdil.ugb.sat.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import m2gdil.ugb.sat.domain.Offre;
import m2gdil.ugb.sat.domain.enumeration.TypeContrat;

/**
 * Spring Data JPA repository for the Offre entity.
 */
@SuppressWarnings("unused")
@Repository
public interface OffreRepository extends JpaRepository<Offre, Long>, JpaSpecificationExecutor<Offre> {

    //sert à effectuer une recherche dynamique sur les offres d'emploi en fonction de critères facultatifs
    @Query("SELECT o FROM Offre o WHERE " +
       "(:typeContrat IS NULL OR o.typeContrat = :typeContrat) AND " +
       "(:localisation IS NULL OR LOWER(o.localisation) LIKE LOWER(CONCAT('%', :localisation, '%'))) AND " +
       "(:poste IS NULL OR LOWER(o.poste) LIKE LOWER(CONCAT('%', :poste, '%')))")
    List<Offre> searchOffres(
        @Param("typeContrat") TypeContrat typeContrat,
        @Param("localisation") String localisation,
        @Param("poste") String poste
    );

 
}//permet d'écrire des requêtes dynamiques avec des critères (Specifications).

