package m2gdil.ugb.sat.service.dto;

import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;

/**
 * A DTO for the {@link m2gdil.ugb.sat.domain.Diplomes} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class DiplomesDTO implements Serializable {

    private Long id;

    private String intituleDiplome;

    private String niveau;

    private String etablissement;

    private Instant dateDebut;

    private Instant dateFin;

    private CandidatDTO candidat;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getIntituleDiplome() {
        return intituleDiplome;
    }

    public void setIntituleDiplome(String intituleDiplome) {
        this.intituleDiplome = intituleDiplome;
    }

    public String getNiveau() {
        return niveau;
    }

    public void setNiveau(String niveau) {
        this.niveau = niveau;
    }

    public String getEtablissement() {
        return etablissement;
    }

    public void setEtablissement(String etablissement) {
        this.etablissement = etablissement;
    }

    public Instant getDateDebut() {
        return dateDebut;
    }

    public void setDateDebut(Instant dateDebut) {
        this.dateDebut = dateDebut;
    }

    public Instant getDateFin() {
        return dateFin;
    }

    public void setDateFin(Instant dateFin) {
        this.dateFin = dateFin;
    }

    public CandidatDTO getCandidat() {
        return candidat;
    }

    public void setCandidat(CandidatDTO candidat) {
        this.candidat = candidat;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof DiplomesDTO)) {
            return false;
        }

        DiplomesDTO diplomesDTO = (DiplomesDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, diplomesDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "DiplomesDTO{" +
            "id=" + getId() +
            ", intituleDiplome='" + getIntituleDiplome() + "'" +
            ", niveau='" + getNiveau() + "'" +
            ", etablissement='" + getEtablissement() + "'" +
            ", dateDebut='" + getDateDebut() + "'" +
            ", dateFin='" + getDateFin() + "'" +
            ", candidat=" + getCandidat() +
            "}";
    }
}
