package m2gdil.ugb.sat.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import m2gdil.ugb.sat.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ExperiencesDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(ExperiencesDTO.class);
        ExperiencesDTO experiencesDTO1 = new ExperiencesDTO();
        experiencesDTO1.setId(1L);
        ExperiencesDTO experiencesDTO2 = new ExperiencesDTO();
        assertThat(experiencesDTO1).isNotEqualTo(experiencesDTO2);
        experiencesDTO2.setId(experiencesDTO1.getId());
        assertThat(experiencesDTO1).isEqualTo(experiencesDTO2);
        experiencesDTO2.setId(2L);
        assertThat(experiencesDTO1).isNotEqualTo(experiencesDTO2);
        experiencesDTO1.setId(null);
        assertThat(experiencesDTO1).isNotEqualTo(experiencesDTO2);
    }
}
