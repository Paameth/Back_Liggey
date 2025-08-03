package m2gdil.ugb.sat.domain;

import static m2gdil.ugb.sat.domain.CandidatTestSamples.*;
import static m2gdil.ugb.sat.domain.CompetencesTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import m2gdil.ugb.sat.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class CompetencesTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Competences.class);
        Competences competences1 = getCompetencesSample1();
        Competences competences2 = new Competences();
        assertThat(competences1).isNotEqualTo(competences2);

        competences2.setId(competences1.getId());
        assertThat(competences1).isEqualTo(competences2);

        competences2 = getCompetencesSample2();
        assertThat(competences1).isNotEqualTo(competences2);
    }

    @Test
    void candidatTest() {
        Competences competences = getCompetencesRandomSampleGenerator();
        Candidat candidatBack = getCandidatRandomSampleGenerator();

        competences.setCandidat(candidatBack);
        assertThat(competences.getCandidat()).isEqualTo(candidatBack);

        competences.candidat(null);
        assertThat(competences.getCandidat()).isNull();
    }
}
