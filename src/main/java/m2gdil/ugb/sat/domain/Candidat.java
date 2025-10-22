package m2gdil.ugb.sat.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;
import m2gdil.ugb.sat.domain.enumeration.TypeContrat;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A Candidat.
 */
@Entity
@Table(name = "candidat")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Candidat implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "cv")
    private String cv;

    @Column(name = "intitule_poste")
    private String intitulePoste;

    @Column(name = "ville")
    private String ville;

    @Enumerated(EnumType.STRING)
    @Column(name = "type_contrat_recherche")
    private TypeContrat typeContratRecherche;

    @Column(name = "salaire_desiree")
    private Integer salaireDesiree;

    @Column(name = "statut")
    private Boolean statut;

    @JsonIgnoreProperties(value = { "user", "recruteur", "candidat" }, allowSetters = true)
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(unique = true)
    private UserProfile user;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "candidat")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(value = { "candidat" }, allowSetters = true)
    private Set<AutresRessources> ressources = new HashSet<>();

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "candidat")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(value = { "candidat" }, allowSetters = true)
    private Set<Competences> competences = new HashSet<>();

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "candidat")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(value = { "candidat" }, allowSetters = true)
    private Set<Diplomes> diplomes = new HashSet<>();

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "candidat")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(value = { "candidat" }, allowSetters = true)
    private Set<Experiences> experiences = new HashSet<>();

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Candidat id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCv() {
        return this.cv;
    }

    public Candidat cv(String cv) {
        this.setCv(cv);
        return this;
    }

    public void setCv(String cv) {
        this.cv = cv;
    }

    public String getIntitulePoste() {
        return this.intitulePoste;
    }

    public Candidat intitulePoste(String intitulePoste) {
        this.setIntitulePoste(intitulePoste);
        return this;
    }

    public void setIntitulePoste(String intitulePoste) {
        this.intitulePoste = intitulePoste;
    }

    public String getVille() {
        return this.ville;
    }

    public Candidat ville(String ville) {
        this.setVille(ville);
        return this;
    }

    public void setVille(String ville) {
        this.ville = ville;
    }

    public TypeContrat getTypeContratRecherche() {
        return this.typeContratRecherche;
    }

    public Candidat typeContratRecherche(TypeContrat typeContratRecherche) {
        this.setTypeContratRecherche(typeContratRecherche);
        return this;
    }

    public void setTypeContratRecherche(TypeContrat typeContratRecherche) {
        this.typeContratRecherche = typeContratRecherche;
    }

    public Integer getSalaireDesiree() {
        return this.salaireDesiree;
    }

    public Candidat salaireDesiree(Integer salaireDesiree) {
        this.setSalaireDesiree(salaireDesiree);
        return this;
    }

    public void setSalaireDesiree(Integer salaireDesiree) {
        this.salaireDesiree = salaireDesiree;
    }

    public Boolean getStatut() {
        return this.statut;
    }

    public Candidat statut(Boolean statut) {
        this.setStatut(statut);
        return this;
    }

    public void setStatut(Boolean statut) {
        this.statut = statut;
    }

    public UserProfile getUser() {
        return this.user;
    }

    public void setUser(UserProfile userProfile) {
        this.user = userProfile;
    }

    public Candidat user(UserProfile userProfile) {
        this.setUser(userProfile);
        return this;
    }

    public Set<AutresRessources> getRessources() {
        return this.ressources;
    }

    public void setRessources(Set<AutresRessources> autresRessources) {
        if (this.ressources != null) {
            this.ressources.forEach(i -> i.setCandidat(null));
        }
        if (autresRessources != null) {
            autresRessources.forEach(i -> i.setCandidat(this));
        }
        this.ressources = autresRessources;
    }

    public Candidat ressources(Set<AutresRessources> autresRessources) {
        this.setRessources(autresRessources);
        return this;
    }

    public Candidat addRessources(AutresRessources autresRessources) {
        this.ressources.add(autresRessources);
        autresRessources.setCandidat(this);
        return this;
    }

    public Candidat removeRessources(AutresRessources autresRessources) {
        this.ressources.remove(autresRessources);
        autresRessources.setCandidat(null);
        return this;
    }

    public Set<Competences> getCompetences() {
        return this.competences;
    }

    public void setCompetences(Set<Competences> competences) {
        if (this.competences != null) {
            this.competences.forEach(i -> i.setCandidat(null));
        }
        if (competences != null) {
            competences.forEach(i -> i.setCandidat(this));
        }
        this.competences = competences;
    }

    public Candidat competences(Set<Competences> competences) {
        this.setCompetences(competences);
        return this;
    }

    public Candidat addCompetences(Competences competences) {
        this.competences.add(competences);
        competences.setCandidat(this);
        return this;
    }

    public Candidat removeCompetences(Competences competences) {
        this.competences.remove(competences);
        competences.setCandidat(null);
        return this;
    }

    public Set<Diplomes> getDiplomes() {
        return this.diplomes;
    }

    public void setDiplomes(Set<Diplomes> diplomes) {
        if (this.diplomes != null) {
            this.diplomes.forEach(i -> i.setCandidat(null));
        }
        if (diplomes != null) {
            diplomes.forEach(i -> i.setCandidat(this));
        }
        this.diplomes = diplomes;
    }

    public Candidat diplomes(Set<Diplomes> diplomes) {
        this.setDiplomes(diplomes);
        return this;
    }

    public Candidat addDiplomes(Diplomes diplomes) {
        this.diplomes.add(diplomes);
        diplomes.setCandidat(this);
        return this;
    }

    public Candidat removeDiplomes(Diplomes diplomes) {
        this.diplomes.remove(diplomes);
        diplomes.setCandidat(null);
        return this;
    }

    public Set<Experiences> getExperiences() {
        return this.experiences;
    }

    public void setExperiences(Set<Experiences> experiences) {
        if (this.experiences != null) {
            this.experiences.forEach(i -> i.setCandidat(null));
        }
        if (experiences != null) {
            experiences.forEach(i -> i.setCandidat(this));
        }
        this.experiences = experiences;
    }

    public Candidat experiences(Set<Experiences> experiences) {
        this.setExperiences(experiences);
        return this;
    }

    public Candidat addExperiences(Experiences experiences) {
        this.experiences.add(experiences);
        experiences.setCandidat(this);
        return this;
    }

    public Candidat removeExperiences(Experiences experiences) {
        this.experiences.remove(experiences);
        experiences.setCandidat(null);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Candidat)) {
            return false;
        }
        return getId() != null && getId().equals(((Candidat) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Candidat{" +
            "id=" + getId() +
            ", cv='" + getCv() + "'" +
            ", intitulePoste='" + getIntitulePoste() + "'" +
            ", ville='" + getVille() + "'" +
            ", typeContratRecherche='" + getTypeContratRecherche() + "'" +
            ", salaireDesiree=" + getSalaireDesiree() +
            ", statut='" + getStatut() + "'" +
            "}";
    }

   
}
