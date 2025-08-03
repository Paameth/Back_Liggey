package m2gdil.ugb.sat.domain;

import static m2gdil.ugb.sat.domain.OffreTestSamples.*;
import static m2gdil.ugb.sat.domain.RecruteurTestSamples.*;
import static m2gdil.ugb.sat.domain.UserProfileTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import java.util.HashSet;
import java.util.Set;
import m2gdil.ugb.sat.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class RecruteurTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Recruteur.class);
        Recruteur recruteur1 = getRecruteurSample1();
        Recruteur recruteur2 = new Recruteur();
        assertThat(recruteur1).isNotEqualTo(recruteur2);

        recruteur2.setId(recruteur1.getId());
        assertThat(recruteur1).isEqualTo(recruteur2);

        recruteur2 = getRecruteurSample2();
        assertThat(recruteur1).isNotEqualTo(recruteur2);
    }

    @Test
    void userTest() {
        Recruteur recruteur = getRecruteurRandomSampleGenerator();
        UserProfile userProfileBack = getUserProfileRandomSampleGenerator();

        recruteur.setUser(userProfileBack);
        assertThat(recruteur.getUser()).isEqualTo(userProfileBack);

        recruteur.user(null);
        assertThat(recruteur.getUser()).isNull();
    }

    @Test
    void offresTest() {
        Recruteur recruteur = getRecruteurRandomSampleGenerator();
        Offre offreBack = getOffreRandomSampleGenerator();

        recruteur.addOffres(offreBack);
        assertThat(recruteur.getOffres()).containsOnly(offreBack);
        assertThat(offreBack.getRecruteur()).isEqualTo(recruteur);

        recruteur.removeOffres(offreBack);
        assertThat(recruteur.getOffres()).doesNotContain(offreBack);
        assertThat(offreBack.getRecruteur()).isNull();

        recruteur.offres(new HashSet<>(Set.of(offreBack)));
        assertThat(recruteur.getOffres()).containsOnly(offreBack);
        assertThat(offreBack.getRecruteur()).isEqualTo(recruteur);

        recruteur.setOffres(new HashSet<>());
        assertThat(recruteur.getOffres()).doesNotContain(offreBack);
        assertThat(offreBack.getRecruteur()).isNull();
    }
}
