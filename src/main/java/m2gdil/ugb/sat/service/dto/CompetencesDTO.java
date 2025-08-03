package m2gdil.ugb.sat.service.dto;

import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the {@link m2gdil.ugb.sat.domain.Competences} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class CompetencesDTO implements Serializable {

    private Long id;

    private String nomCompetence;

    private CandidatDTO candidat;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNomCompetence() {
        return nomCompetence;
    }

    public void setNomCompetence(String nomCompetence) {
        this.nomCompetence = nomCompetence;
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
        if (!(o instanceof CompetencesDTO)) {
            return false;
        }

        CompetencesDTO competencesDTO = (CompetencesDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, competencesDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "CompetencesDTO{" +
            "id=" + getId() +
            ", nomCompetence='" + getNomCompetence() + "'" +
            ", candidat=" + getCandidat() +
            "}";
    }
}
