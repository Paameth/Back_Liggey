package m2gdil.ugb.sat.domain;

import static m2gdil.ugb.sat.domain.AutresRessourcesTestSamples.*;
import static m2gdil.ugb.sat.domain.CandidatTestSamples.*;
import static m2gdil.ugb.sat.domain.CompetencesTestSamples.*;
import static m2gdil.ugb.sat.domain.DiplomesTestSamples.*;
import static m2gdil.ugb.sat.domain.ExperiencesTestSamples.*;
import static m2gdil.ugb.sat.domain.UserProfileTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import java.util.HashSet;
import java.util.Set;
import m2gdil.ugb.sat.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class CandidatTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Candidat.class);
        Candidat candidat1 = getCandidatSample1();
        Candidat candidat2 = new Candidat();
        assertThat(candidat1).isNotEqualTo(candidat2);

        candidat2.setId(candidat1.getId());
        assertThat(candidat1).isEqualTo(candidat2);

        candidat2 = getCandidatSample2();
        assertThat(candidat1).isNotEqualTo(candidat2);
    }

    @Test
    void userTest() {
        Candidat candidat = getCandidatRandomSampleGenerator();
        UserProfile userProfileBack = getUserProfileRandomSampleGenerator();

        candidat.setUser(userProfileBack);
        assertThat(candidat.getUser()).isEqualTo(userProfileBack);

        candidat.user(null);
        assertThat(candidat.getUser()).isNull();
    }

    @Test
    void ressourcesTest() {
        Candidat candidat = getCandidatRandomSampleGenerator();
        AutresRessources autresRessourcesBack = getAutresRessourcesRandomSampleGenerator();

        candidat.addRessources(autresRessourcesBack);
        assertThat(candidat.getRessources()).containsOnly(autresRessourcesBack);
        assertThat(autresRessourcesBack.getCandidat()).isEqualTo(candidat);

        candidat.removeRessources(autresRessourcesBack);
        assertThat(candidat.getRessources()).doesNotContain(autresRessourcesBack);
        assertThat(autresRessourcesBack.getCandidat()).isNull();

        candidat.ressources(new HashSet<>(Set.of(autresRessourcesBack)));
        assertThat(candidat.getRessources()).containsOnly(autresRessourcesBack);
        assertThat(autresRessourcesBack.getCandidat()).isEqualTo(candidat);

        candidat.setRessources(new HashSet<>());
        assertThat(candidat.getRessources()).doesNotContain(autresRessourcesBack);
        assertThat(autresRessourcesBack.getCandidat()).isNull();
    }

    @Test
    void competencesTest() {
        Candidat candidat = getCandidatRandomSampleGenerator();
        Competences competencesBack = getCompetencesRandomSampleGenerator();

        candidat.addCompetences(competencesBack);
        assertThat(candidat.getCompetences()).containsOnly(competencesBack);
        assertThat(competencesBack.getCandidat()).isEqualTo(candidat);

        candidat.removeCompetences(competencesBack);
        assertThat(candidat.getCompetences()).doesNotContain(competencesBack);
        assertThat(competencesBack.getCandidat()).isNull();

        candidat.competences(new HashSet<>(Set.of(competencesBack)));
        assertThat(candidat.getCompetences()).containsOnly(competencesBack);
        assertThat(competencesBack.getCandidat()).isEqualTo(candidat);

        candidat.setCompetences(new HashSet<>());
        assertThat(candidat.getCompetences()).doesNotContain(competencesBack);
        assertThat(competencesBack.getCandidat()).isNull();
    }

    @Test
    void diplomesTest() {
        Candidat candidat = getCandidatRandomSampleGenerator();
        Diplomes diplomesBack = getDiplomesRandomSampleGenerator();

        candidat.addDiplomes(diplomesBack);
        assertThat(candidat.getDiplomes()).containsOnly(diplomesBack);
        assertThat(diplomesBack.getCandidat()).isEqualTo(candidat);

        candidat.removeDiplomes(diplomesBack);
        assertThat(candidat.getDiplomes()).doesNotContain(diplomesBack);
        assertThat(diplomesBack.getCandidat()).isNull();

        candidat.diplomes(new HashSet<>(Set.of(diplomesBack)));
        assertThat(candidat.getDiplomes()).containsOnly(diplomesBack);
        assertThat(diplomesBack.getCandidat()).isEqualTo(candidat);

        candidat.setDiplomes(new HashSet<>());
        assertThat(candidat.getDiplomes()).doesNotContain(diplomesBack);
        assertThat(diplomesBack.getCandidat()).isNull();
    }

    @Test
    void experiencesTest() {
        Candidat candidat = getCandidatRandomSampleGenerator();
        Experiences experiencesBack = getExperiencesRandomSampleGenerator();

        candidat.addExperiences(experiencesBack);
        assertThat(candidat.getExperiences()).containsOnly(experiencesBack);
        assertThat(experiencesBack.getCandidat()).isEqualTo(candidat);

        candidat.removeExperiences(experiencesBack);
        assertThat(candidat.getExperiences()).doesNotContain(experiencesBack);
        assertThat(experiencesBack.getCandidat()).isNull();

        candidat.experiences(new HashSet<>(Set.of(experiencesBack)));
        assertThat(candidat.getExperiences()).containsOnly(experiencesBack);
        assertThat(experiencesBack.getCandidat()).isEqualTo(candidat);

        candidat.setExperiences(new HashSet<>());
        assertThat(candidat.getExperiences()).doesNotContain(experiencesBack);
        assertThat(experiencesBack.getCandidat()).isNull();
    }
}
