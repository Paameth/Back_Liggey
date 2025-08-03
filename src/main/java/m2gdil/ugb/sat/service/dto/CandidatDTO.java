package m2gdil.ugb.sat.service.dto;

import java.io.Serializable;
import java.util.Objects;
import m2gdil.ugb.sat.domain.enumeration.TypeContrat;

/**
 * A DTO for the {@link m2gdil.ugb.sat.domain.Candidat} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class CandidatDTO implements Serializable {

    private Long id;

    private String cv;

    private String intitulePoste;

    private String ville;

    private TypeContrat typeContratRecherche;

    private Integer salaireDesiree;

    private Boolean statut;

    private UserProfileDTO user;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCv() {
        return cv;
    }

    public void setCv(String cv) {
        this.cv = cv;
    }

    public String getIntitulePoste() {
        return intitulePoste;
    }

    public void setIntitulePoste(String intitulePoste) {
        this.intitulePoste = intitulePoste;
    }

    public String getVille() {
        return ville;
    }

    public void setVille(String ville) {
        this.ville = ville;
    }

    public TypeContrat getTypeContratRecherche() {
        return typeContratRecherche;
    }

    public void setTypeContratRecherche(TypeContrat typeContratRecherche) {
        this.typeContratRecherche = typeContratRecherche;
    }

    public Integer getSalaireDesiree() {
        return salaireDesiree;
    }

    public void setSalaireDesiree(Integer salaireDesiree) {
        this.salaireDesiree = salaireDesiree;
    }

    public Boolean getStatut() {
        return statut;
    }

    public void setStatut(Boolean statut) {
        this.statut = statut;
    }

    public UserProfileDTO getUser() {
        return user;
    }

    public void setUser(UserProfileDTO user) {
        this.user = user;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof CandidatDTO)) {
            return false;
        }

        CandidatDTO candidatDTO = (CandidatDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, candidatDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "CandidatDTO{" +
            "id=" + getId() +
            ", cv='" + getCv() + "'" +
            ", intitulePoste='" + getIntitulePoste() + "'" +
            ", ville='" + getVille() + "'" +
            ", typeContratRecherche='" + getTypeContratRecherche() + "'" +
            ", salaireDesiree=" + getSalaireDesiree() +
            ", statut='" + getStatut() + "'" +
            ", user=" + getUser() +
            "}";
    }
}
