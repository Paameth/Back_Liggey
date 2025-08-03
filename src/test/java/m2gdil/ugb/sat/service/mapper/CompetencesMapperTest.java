package m2gdil.ugb.sat.service.mapper;

import static m2gdil.ugb.sat.domain.CompetencesAsserts.*;
import static m2gdil.ugb.sat.domain.CompetencesTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class CompetencesMapperTest {

    private CompetencesMapper competencesMapper;

    @BeforeEach
    void setUp() {
        competencesMapper = new CompetencesMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getCompetencesSample1();
        var actual = competencesMapper.toEntity(competencesMapper.toDto(expected));
        assertCompetencesAllPropertiesEquals(expected, actual);
    }
}
