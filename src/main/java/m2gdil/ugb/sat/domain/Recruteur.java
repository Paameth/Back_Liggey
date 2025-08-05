package m2gdil.ugb.sat.domain;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

/**
 * A Recruteur.
 */
@Entity
@Table(name = "recruteur")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Recruteur implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

   
    @Column(name = "nom_entreprise", nullable = false)
    private String nomEntreprise;

   
    @Column(name = "secteur_entreprise", nullable = false)
    private String secteurEntreprise;

    @JsonIgnoreProperties(value = { "user", "recruteur", "candidat" }, allowSetters = true)
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(unique = true)
    private UserProfile user;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "recruteur")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(value = { "recruteur" }, allowSetters = true)
    private Set<Offre> offres = new HashSet<>();

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Recruteur id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNomEntreprise() {
        return this.nomEntreprise;
    }

    public Recruteur nomEntreprise(String nomEntreprise) {
        this.setNomEntreprise(nomEntreprise);
        return this;
    }

    public void setNomEntreprise(String nomEntreprise) {
        this.nomEntreprise = nomEntreprise;
    }

    public String getSecteurEntreprise() {
        return this.secteurEntreprise;
    }

    public Recruteur secteurEntreprise(String secteurEntreprise) {
        this.setSecteurEntreprise(secteurEntreprise);
        return this;
    }

    public void setSecteurEntreprise(String secteurEntreprise) {
        this.secteurEntreprise = secteurEntreprise;
    }

    public UserProfile getUser() {
        return this.user;
    }

    public void setUser(UserProfile userProfile) {
        this.user = userProfile;
    }

    public Recruteur user(UserProfile userProfile) {
        this.setUser(userProfile);
        return this;
    }

    public Set<Offre> getOffres() {
        return this.offres;
    }

    public void setOffres(Set<Offre> offres) {
        if (this.offres != null) {
            this.offres.forEach(i -> i.setRecruteur(null));
        }
        if (offres != null) {
            offres.forEach(i -> i.setRecruteur(this));
        }
        this.offres = offres;
    }

    public Recruteur offres(Set<Offre> offres) {
        this.setOffres(offres);
        return this;
    }

    public Recruteur addOffres(Offre offre) {
        this.offres.add(offre);
        offre.setRecruteur(this);
        return this;
    }

    public Recruteur removeOffres(Offre offre) {
        this.offres.remove(offre);
        offre.setRecruteur(null);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Recruteur)) {
            return false;
        }
        return getId() != null && getId().equals(((Recruteur) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Recruteur{" +
            "id=" + getId() +
            ", nomEntreprise='" + getNomEntreprise() + "'" +
            ", secteurEntreprise='" + getSecteurEntreprise() + "'" +
            "}";
    }
}
