package m2gdil.ugb.sat.service.dto;

import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the {@link m2gdil.ugb.sat.domain.Recruteur} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class RecruteurDTO implements Serializable {

    private Long id;

    @NotNull
    private String nomEntreprise;

    @NotNull
    private String secteurEntreprise;

    private UserProfileDTO user;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNomEntreprise() {
        return nomEntreprise;
    }

    public void setNomEntreprise(String nomEntreprise) {
        this.nomEntreprise = nomEntreprise;
    }

    public String getSecteurEntreprise() {
        return secteurEntreprise;
    }

    public void setSecteurEntreprise(String secteurEntreprise) {
        this.secteurEntreprise = secteurEntreprise;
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
        if (!(o instanceof RecruteurDTO)) {
            return false;
        }

        RecruteurDTO recruteurDTO = (RecruteurDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, recruteurDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "RecruteurDTO{" +
            "id=" + getId() +
            ", nomEntreprise='" + getNomEntreprise() + "'" +
            ", secteurEntreprise='" + getSecteurEntreprise() + "'" +
            ", user=" + getUser() +
            "}";
    }
}
