package m2gdil.ugb.sat.service.dto;

import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the {@link m2gdil.ugb.sat.domain.AutresRessources} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class AutresRessourcesDTO implements Serializable {

    private Long id;

    private String liens;

    private String fichiers;

    private CandidatDTO candidat;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getLiens() {
        return liens;
    }

    public void setLiens(String liens) {
        this.liens = liens;
    }

    public String getFichiers() {
        return fichiers;
    }

    public void setFichiers(String fichiers) {
        this.fichiers = fichiers;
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
        if (!(o instanceof AutresRessourcesDTO)) {
            return false;
        }

        AutresRessourcesDTO autresRessourcesDTO = (AutresRessourcesDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, autresRessourcesDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "AutresRessourcesDTO{" +
            "id=" + getId() +
            ", liens='" + getLiens() + "'" +
            ", fichiers='" + getFichiers() + "'" +
            ", candidat=" + getCandidat() +
            "}";
    }
}
