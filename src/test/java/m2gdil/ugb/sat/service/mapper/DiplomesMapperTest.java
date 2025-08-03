package m2gdil.ugb.sat.service.mapper;

import static m2gdil.ugb.sat.domain.DiplomesAsserts.*;
import static m2gdil.ugb.sat.domain.DiplomesTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class DiplomesMapperTest {

    private DiplomesMapper diplomesMapper;

    @BeforeEach
    void setUp() {
        diplomesMapper = new DiplomesMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getDiplomesSample1();
        var actual = diplomesMapper.toEntity(diplomesMapper.toDto(expected));
        assertDiplomesAllPropertiesEquals(expected, actual);
    }
}
