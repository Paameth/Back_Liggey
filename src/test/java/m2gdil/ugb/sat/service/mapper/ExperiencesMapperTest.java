package m2gdil.ugb.sat.service.mapper;

import static m2gdil.ugb.sat.domain.ExperiencesAsserts.*;
import static m2gdil.ugb.sat.domain.ExperiencesTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ExperiencesMapperTest {

    private ExperiencesMapper experiencesMapper;

    @BeforeEach
    void setUp() {
        experiencesMapper = new ExperiencesMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getExperiencesSample1();
        var actual = experiencesMapper.toEntity(experiencesMapper.toDto(expected));
        assertExperiencesAllPropertiesEquals(expected, actual);
    }
}
