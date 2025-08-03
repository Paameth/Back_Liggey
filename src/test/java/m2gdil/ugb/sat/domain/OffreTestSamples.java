package m2gdil.ugb.sat.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class OffreTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + (2 * Short.MAX_VALUE));

    public static Offre getOffreSample1() {
        return new Offre()
            .id(1L)
            .intitule("intitule1")
            .description("description1")
            .poste("poste1")
            .photo("photo1")
            .localisation("localisation1")
            .remuneration(1)
            .nombrePostes(1);
    }

    public static Offre getOffreSample2() {
        return new Offre()
            .id(2L)
            .intitule("intitule2")
            .description("description2")
            .poste("poste2")
            .photo("photo2")
            .localisation("localisation2")
            .remuneration(2)
            .nombrePostes(2);
    }

    public static Offre getOffreRandomSampleGenerator() {
        return new Offre()
            .id(longCount.incrementAndGet())
            .intitule(UUID.randomUUID().toString())
            .description(UUID.randomUUID().toString())
            .poste(UUID.randomUUID().toString())
            .photo(UUID.randomUUID().toString())
            .localisation(UUID.randomUUID().toString())
            .remuneration(intCount.incrementAndGet())
            .nombrePostes(intCount.incrementAndGet());
    }
}
