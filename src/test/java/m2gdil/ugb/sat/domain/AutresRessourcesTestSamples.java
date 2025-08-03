package m2gdil.ugb.sat.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class AutresRessourcesTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    public static AutresRessources getAutresRessourcesSample1() {
        return new AutresRessources().id(1L).liens("liens1").fichiers("fichiers1");
    }

    public static AutresRessources getAutresRessourcesSample2() {
        return new AutresRessources().id(2L).liens("liens2").fichiers("fichiers2");
    }

    public static AutresRessources getAutresRessourcesRandomSampleGenerator() {
        return new AutresRessources()
            .id(longCount.incrementAndGet())
            .liens(UUID.randomUUID().toString())
            .fichiers(UUID.randomUUID().toString());
    }
}
