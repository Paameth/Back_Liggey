package m2gdil.ugb.sat.service.dto;

import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.util.Objects;
import m2gdil.ugb.sat.domain.enumeration.TypeContrat;

/**
 * A DTO for the {@link m2gdil.ugb.sat.domain.Experiences} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ExperiencesDTO implements Serializable {

    private Long id;

    @NotNull
    private String poste;

    @NotNull
    private String ville;

    private TypeContrat typeContrat;

    @NotNull
    private String entreprise;

    private CandidatDTO candidat;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPoste() {
        return poste;
    }

    public void setPoste(String poste) {
        this.poste = poste;
    }

    public String getVille() {
        return ville;
    }

    public void setVille(String ville) {
        this.ville = ville;
    }

    public TypeContrat getTypeContrat() {
        return typeContrat;
    }

    public void setTypeContrat(TypeContrat typeContrat) {
        this.typeContrat = typeContrat;
    }

    public String getEntreprise() {
        return entreprise;
    }

    public void setEntreprise(String entreprise) {
        this.entreprise = entreprise;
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
        if (!(o instanceof ExperiencesDTO)) {
            return false;
        }

        ExperiencesDTO experiencesDTO = (ExperiencesDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, experiencesDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ExperiencesDTO{" +
            "id=" + getId() +
            ", poste='" + getPoste() + "'" +
            ", ville='" + getVille() + "'" +
            ", typeContrat='" + getTypeContrat() + "'" +
            ", entreprise='" + getEntreprise() + "'" +
            ", candidat=" + getCandidat() +
            "}";
    }
}
