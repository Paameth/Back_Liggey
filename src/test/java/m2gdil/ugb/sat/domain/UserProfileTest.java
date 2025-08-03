package m2gdil.ugb.sat.domain;

import static m2gdil.ugb.sat.domain.CandidatTestSamples.*;
import static m2gdil.ugb.sat.domain.RecruteurTestSamples.*;
import static m2gdil.ugb.sat.domain.UserProfileTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import m2gdil.ugb.sat.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class UserProfileTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(UserProfile.class);
        UserProfile userProfile1 = getUserProfileSample1();
        UserProfile userProfile2 = new UserProfile();
        assertThat(userProfile1).isNotEqualTo(userProfile2);

        userProfile2.setId(userProfile1.getId());
        assertThat(userProfile1).isEqualTo(userProfile2);

        userProfile2 = getUserProfileSample2();
        assertThat(userProfile1).isNotEqualTo(userProfile2);
    }

    @Test
    void recruteurTest() {
        UserProfile userProfile = getUserProfileRandomSampleGenerator();
        Recruteur recruteurBack = getRecruteurRandomSampleGenerator();

        userProfile.setRecruteur(recruteurBack);
        assertThat(userProfile.getRecruteur()).isEqualTo(recruteurBack);
        assertThat(recruteurBack.getUser()).isEqualTo(userProfile);

        userProfile.recruteur(null);
        assertThat(userProfile.getRecruteur()).isNull();
        assertThat(recruteurBack.getUser()).isNull();
    }

    @Test
    void candidatTest() {
        UserProfile userProfile = getUserProfileRandomSampleGenerator();
        Candidat candidatBack = getCandidatRandomSampleGenerator();

        userProfile.setCandidat(candidatBack);
        assertThat(userProfile.getCandidat()).isEqualTo(candidatBack);
        assertThat(candidatBack.getUser()).isEqualTo(userProfile);

        userProfile.candidat(null);
        assertThat(userProfile.getCandidat()).isNull();
        assertThat(candidatBack.getUser()).isNull();
    }
}
