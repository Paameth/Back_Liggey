package m2gdil.ugb.sat.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class DiplomesTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    public static Diplomes getDiplomesSample1() {
        return new Diplomes().id(1L).intituleDiplome("intituleDiplome1").niveau("niveau1").etablissement("etablissement1");
    }

    public static Diplomes getDiplomesSample2() {
        return new Diplomes().id(2L).intituleDiplome("intituleDiplome2").niveau("niveau2").etablissement("etablissement2");
    }

    public static Diplomes getDiplomesRandomSampleGenerator() {
        return new Diplomes()
            .id(longCount.incrementAndGet())
            .intituleDiplome(UUID.randomUUID().toString())
            .niveau(UUID.randomUUID().toString())
            .etablissement(UUID.randomUUID().toString());
    }
}
