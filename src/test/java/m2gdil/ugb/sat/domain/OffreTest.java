package m2gdil.ugb.sat.domain;

import static m2gdil.ugb.sat.domain.OffreTestSamples.*;
import static m2gdil.ugb.sat.domain.RecruteurTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import m2gdil.ugb.sat.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class OffreTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Offre.class);
        Offre offre1 = getOffreSample1();
        Offre offre2 = new Offre();
        assertThat(offre1).isNotEqualTo(offre2);

        offre2.setId(offre1.getId());
        assertThat(offre1).isEqualTo(offre2);

        offre2 = getOffreSample2();
        assertThat(offre1).isNotEqualTo(offre2);
    }

    @Test
    void recruteurTest() {
        Offre offre = getOffreRandomSampleGenerator();
        Recruteur recruteurBack = getRecruteurRandomSampleGenerator();

        offre.setRecruteur(recruteurBack);
        assertThat(offre.getRecruteur()).isEqualTo(recruteurBack);

        offre.recruteur(null);
        assertThat(offre.getRecruteur()).isNull();
    }
}
