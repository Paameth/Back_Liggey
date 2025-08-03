package m2gdil.ugb.sat.domain;

import static m2gdil.ugb.sat.domain.CandidatTestSamples.*;
import static m2gdil.ugb.sat.domain.ExperiencesTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import m2gdil.ugb.sat.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ExperiencesTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Experiences.class);
        Experiences experiences1 = getExperiencesSample1();
        Experiences experiences2 = new Experiences();
        assertThat(experiences1).isNotEqualTo(experiences2);

        experiences2.setId(experiences1.getId());
        assertThat(experiences1).isEqualTo(experiences2);

        experiences2 = getExperiencesSample2();
        assertThat(experiences1).isNotEqualTo(experiences2);
    }

    @Test
    void candidatTest() {
        Experiences experiences = getExperiencesRandomSampleGenerator();
        Candidat candidatBack = getCandidatRandomSampleGenerator();

        experiences.setCandidat(candidatBack);
        assertThat(experiences.getCandidat()).isEqualTo(candidatBack);

        experiences.candidat(null);
        assertThat(experiences.getCandidat()).isNull();
    }
}
