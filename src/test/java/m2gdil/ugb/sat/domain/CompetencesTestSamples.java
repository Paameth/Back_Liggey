package m2gdil.ugb.sat.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class CompetencesTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    public static Competences getCompetencesSample1() {
        return new Competences().id(1L).nomCompetence("nomCompetence1");
    }

    public static Competences getCompetencesSample2() {
        return new Competences().id(2L).nomCompetence("nomCompetence2");
    }

    public static Competences getCompetencesRandomSampleGenerator() {
        return new Competences().id(longCount.incrementAndGet()).nomCompetence(UUID.randomUUID().toString());
    }
}
