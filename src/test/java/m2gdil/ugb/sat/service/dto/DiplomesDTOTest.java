package m2gdil.ugb.sat.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import m2gdil.ugb.sat.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class DiplomesDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(DiplomesDTO.class);
        DiplomesDTO diplomesDTO1 = new DiplomesDTO();
        diplomesDTO1.setId(1L);
        DiplomesDTO diplomesDTO2 = new DiplomesDTO();
        assertThat(diplomesDTO1).isNotEqualTo(diplomesDTO2);
        diplomesDTO2.setId(diplomesDTO1.getId());
        assertThat(diplomesDTO1).isEqualTo(diplomesDTO2);
        diplomesDTO2.setId(2L);
        assertThat(diplomesDTO1).isNotEqualTo(diplomesDTO2);
        diplomesDTO1.setId(null);
        assertThat(diplomesDTO1).isNotEqualTo(diplomesDTO2);
    }
}
