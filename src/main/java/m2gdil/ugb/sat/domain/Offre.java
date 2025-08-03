package m2gdil.ugb.sat.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.time.Instant;
import m2gdil.ugb.sat.domain.enumeration.TypeContrat;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A Offre.
 */
@Entity
@Table(name = "offre")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Offre implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "intitule", nullable = false)
    private String intitule;

    @NotNull
    @Column(name = "description", nullable = false)
    private String description;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "type_contrat", nullable = false)
    private TypeContrat typeContrat;

    @NotNull
    @Column(name = "poste", nullable = false)
    private String poste;

    @Column(name = "photo")
    private String photo;

    @NotNull
    @Column(name = "localisation", nullable = false)
    private String localisation;

    @NotNull
    @Column(name = "remuneration", nullable = false)
    private Integer remuneration;

    @NotNull
    @Column(name = "date_publication", nullable = false)
    private Instant datePublication;

    @Column(name = "date_expiration")
    private Instant dateExpiration;

    @Column(name = "nombre_postes")
    private Integer nombrePostes;

    @NotNull
    @Column(name = "statut", nullable = false)
    private Boolean statut;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "user", "offres" }, allowSetters = true)
    private Recruteur recruteur;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Offre id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getIntitule() {
        return this.intitule;
    }

    public Offre intitule(String intitule) {
        this.setIntitule(intitule);
        return this;
    }

    public void setIntitule(String intitule) {
        this.intitule = intitule;
    }

    public String getDescription() {
        return this.description;
    }

    public Offre description(String description) {
        this.setDescription(description);
        return this;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public TypeContrat getTypeContrat() {
        return this.typeContrat;
    }

    public Offre typeContrat(TypeContrat typeContrat) {
        this.setTypeContrat(typeContrat);
        return this;
    }

    public void setTypeContrat(TypeContrat typeContrat) {
        this.typeContrat = typeContrat;
    }

    public String getPoste() {
        return this.poste;
    }

    public Offre poste(String poste) {
        this.setPoste(poste);
        return this;
    }

    public void setPoste(String poste) {
        this.poste = poste;
    }

    public String getPhoto() {
        return this.photo;
    }

    public Offre photo(String photo) {
        this.setPhoto(photo);
        return this;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
    }

    public String getLocalisation() {
        return this.localisation;
    }

    public Offre localisation(String localisation) {
        this.setLocalisation(localisation);
        return this;
    }

    public void setLocalisation(String localisation) {
        this.localisation = localisation;
    }

    public Integer getRemuneration() {
        return this.remuneration;
    }

    public Offre remuneration(Integer remuneration) {
        this.setRemuneration(remuneration);
        return this;
    }

    public void setRemuneration(Integer remuneration) {
        this.remuneration = remuneration;
    }

    public Instant getDatePublication() {
        return this.datePublication;
    }

    public Offre datePublication(Instant datePublication) {
        this.setDatePublication(datePublication);
        return this;
    }

    public void setDatePublication(Instant datePublication) {
        this.datePublication = datePublication;
    }

    public Instant getDateExpiration() {
        return this.dateExpiration;
    }

    public Offre dateExpiration(Instant dateExpiration) {
        this.setDateExpiration(dateExpiration);
        return this;
    }

    public void setDateExpiration(Instant dateExpiration) {
        this.dateExpiration = dateExpiration;
    }

    public Integer getNombrePostes() {
        return this.nombrePostes;
    }

    public Offre nombrePostes(Integer nombrePostes) {
        this.setNombrePostes(nombrePostes);
        return this;
    }

    public void setNombrePostes(Integer nombrePostes) {
        this.nombrePostes = nombrePostes;
    }

    public Boolean getStatut() {
        return this.statut;
    }

    public Offre statut(Boolean statut) {
        this.setStatut(statut);
        return this;
    }

    public void setStatut(Boolean statut) {
        this.statut = statut;
    }

    public Recruteur getRecruteur() {
        return this.recruteur;
    }

    public void setRecruteur(Recruteur recruteur) {
        this.recruteur = recruteur;
    }

    public Offre recruteur(Recruteur recruteur) {
        this.setRecruteur(recruteur);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Offre)) {
            return false;
        }
        return getId() != null && getId().equals(((Offre) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Offre{" +
            "id=" + getId() +
            ", intitule='" + getIntitule() + "'" +
            ", description='" + getDescription() + "'" +
            ", typeContrat='" + getTypeContrat() + "'" +
            ", poste='" + getPoste() + "'" +
            ", photo='" + getPhoto() + "'" +
            ", localisation='" + getLocalisation() + "'" +
            ", remuneration=" + getRemuneration() +
            ", datePublication='" + getDatePublication() + "'" +
            ", dateExpiration='" + getDateExpiration() + "'" +
            ", nombrePostes=" + getNombrePostes() +
            ", statut='" + getStatut() + "'" +
            "}";
    }
}
