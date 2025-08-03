package m2gdil.ugb.sat.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class ExperiencesTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    public static Experiences getExperiencesSample1() {
        return new Experiences().id(1L).poste("poste1").ville("ville1").entreprise("entreprise1");
    }

    public static Experiences getExperiencesSample2() {
        return new Experiences().id(2L).poste("poste2").ville("ville2").entreprise("entreprise2");
    }

    public static Experiences getExperiencesRandomSampleGenerator() {
        return new Experiences()
            .id(longCount.incrementAndGet())
            .poste(UUID.randomUUID().toString())
            .ville(UUID.randomUUID().toString())
            .entreprise(UUID.randomUUID().toString());
    }
}
