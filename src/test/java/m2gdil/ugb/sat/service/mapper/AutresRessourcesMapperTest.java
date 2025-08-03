package m2gdil.ugb.sat.service.mapper;

import static m2gdil.ugb.sat.domain.AutresRessourcesAsserts.*;
import static m2gdil.ugb.sat.domain.AutresRessourcesTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class AutresRessourcesMapperTest {

    private AutresRessourcesMapper autresRessourcesMapper;

    @BeforeEach
    void setUp() {
        autresRessourcesMapper = new AutresRessourcesMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getAutresRessourcesSample1();
        var actual = autresRessourcesMapper.toEntity(autresRessourcesMapper.toDto(expected));
        assertAutresRessourcesAllPropertiesEquals(expected, actual);
    }
}
