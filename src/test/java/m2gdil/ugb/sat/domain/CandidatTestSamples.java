package m2gdil.ugb.sat.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class CandidatTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + (2 * Short.MAX_VALUE));

    public static Candidat getCandidatSample1() {
        return new Candidat().id(1L).cv("cv1").intitulePoste("intitulePoste1").ville("ville1").salaireDesiree(1);
    }

    public static Candidat getCandidatSample2() {
        return new Candidat().id(2L).cv("cv2").intitulePoste("intitulePoste2").ville("ville2").salaireDesiree(2);
    }

    public static Candidat getCandidatRandomSampleGenerator() {
        return new Candidat()
            .id(longCount.incrementAndGet())
            .cv(UUID.randomUUID().toString())
            .intitulePoste(UUID.randomUUID().toString())
            .ville(UUID.randomUUID().toString())
            .salaireDesiree(intCount.incrementAndGet());
    }
}
