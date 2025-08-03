package m2gdil.ugb.sat.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import m2gdil.ugb.sat.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class CompetencesDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(CompetencesDTO.class);
        CompetencesDTO competencesDTO1 = new CompetencesDTO();
        competencesDTO1.setId(1L);
        CompetencesDTO competencesDTO2 = new CompetencesDTO();
        assertThat(competencesDTO1).isNotEqualTo(competencesDTO2);
        competencesDTO2.setId(competencesDTO1.getId());
        assertThat(competencesDTO1).isEqualTo(competencesDTO2);
        competencesDTO2.setId(2L);
        assertThat(competencesDTO1).isNotEqualTo(competencesDTO2);
        competencesDTO1.setId(null);
        assertThat(competencesDTO1).isNotEqualTo(competencesDTO2);
    }
}
