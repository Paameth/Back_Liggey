package m2gdil.ugb.sat.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.io.Serializable;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A AutresRessources.
 */
@Entity
@Table(name = "autres_ressources")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class AutresRessources implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "liens")
    private String liens;

    @Column(name = "fichiers")
    private String fichiers;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "user", "ressources", "competences", "diplomes", "experiences" }, allowSetters = true)
    private Candidat candidat;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public AutresRessources id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getLiens() {
        return this.liens;
    }

    public AutresRessources liens(String liens) {
        this.setLiens(liens);
        return this;
    }

    public void setLiens(String liens) {
        this.liens = liens;
    }

    public String getFichiers() {
        return this.fichiers;
    }

    public AutresRessources fichiers(String fichiers) {
        this.setFichiers(fichiers);
        return this;
    }

    public void setFichiers(String fichiers) {
        this.fichiers = fichiers;
    }

    public Candidat getCandidat() {
        return this.candidat;
    }

    public void setCandidat(Candidat candidat) {
        this.candidat = candidat;
    }

    public AutresRessources candidat(Candidat candidat) {
        this.setCandidat(candidat);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof AutresRessources)) {
            return false;
        }
        return getId() != null && getId().equals(((AutresRessources) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "AutresRessources{" +
            "id=" + getId() +
            ", liens='" + getLiens() + "'" +
            ", fichiers='" + getFichiers() + "'" +
            "}";
    }
}
