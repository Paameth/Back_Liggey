package m2gdil.ugb.sat.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import m2gdil.ugb.sat.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class AutresRessourcesDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(AutresRessourcesDTO.class);
        AutresRessourcesDTO autresRessourcesDTO1 = new AutresRessourcesDTO();
        autresRessourcesDTO1.setId(1L);
        AutresRessourcesDTO autresRessourcesDTO2 = new AutresRessourcesDTO();
        assertThat(autresRessourcesDTO1).isNotEqualTo(autresRessourcesDTO2);
        autresRessourcesDTO2.setId(autresRessourcesDTO1.getId());
        assertThat(autresRessourcesDTO1).isEqualTo(autresRessourcesDTO2);
        autresRessourcesDTO2.setId(2L);
        assertThat(autresRessourcesDTO1).isNotEqualTo(autresRessourcesDTO2);
        autresRessourcesDTO1.setId(null);
        assertThat(autresRessourcesDTO1).isNotEqualTo(autresRessourcesDTO2);
    }
}
