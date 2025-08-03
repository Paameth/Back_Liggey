package m2gdil.ugb.sat.domain;

import static m2gdil.ugb.sat.domain.AutresRessourcesTestSamples.*;
import static m2gdil.ugb.sat.domain.CandidatTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import m2gdil.ugb.sat.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class AutresRessourcesTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(AutresRessources.class);
        AutresRessources autresRessources1 = getAutresRessourcesSample1();
        AutresRessources autresRessources2 = new AutresRessources();
        assertThat(autresRessources1).isNotEqualTo(autresRessources2);

        autresRessources2.setId(autresRessources1.getId());
        assertThat(autresRessources1).isEqualTo(autresRessources2);

        autresRessources2 = getAutresRessourcesSample2();
        assertThat(autresRessources1).isNotEqualTo(autresRessources2);
    }

    @Test
    void candidatTest() {
        AutresRessources autresRessources = getAutresRessourcesRandomSampleGenerator();
        Candidat candidatBack = getCandidatRandomSampleGenerator();

        autresRessources.setCandidat(candidatBack);
        assertThat(autresRessources.getCandidat()).isEqualTo(candidatBack);

        autresRessources.candidat(null);
        assertThat(autresRessources.getCandidat()).isNull();
    }
}
