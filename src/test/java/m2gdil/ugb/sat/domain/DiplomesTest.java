package m2gdil.ugb.sat.domain;

import static m2gdil.ugb.sat.domain.CandidatTestSamples.*;
import static m2gdil.ugb.sat.domain.DiplomesTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import m2gdil.ugb.sat.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class DiplomesTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Diplomes.class);
        Diplomes diplomes1 = getDiplomesSample1();
        Diplomes diplomes2 = new Diplomes();
        assertThat(diplomes1).isNotEqualTo(diplomes2);

        diplomes2.setId(diplomes1.getId());
        assertThat(diplomes1).isEqualTo(diplomes2);

        diplomes2 = getDiplomesSample2();
        assertThat(diplomes1).isNotEqualTo(diplomes2);
    }

    @Test
    void candidatTest() {
        Diplomes diplomes = getDiplomesRandomSampleGenerator();
        Candidat candidatBack = getCandidatRandomSampleGenerator();

        diplomes.setCandidat(candidatBack);
        assertThat(diplomes.getCandidat()).isEqualTo(candidatBack);

        diplomes.candidat(null);
        assertThat(diplomes.getCandidat()).isNull();
    }
}
