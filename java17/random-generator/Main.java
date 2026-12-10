import java.util.random.RandomGenerator;
import java.util.random.RandomGeneratorFactory;

/**
 * Demonstrates Java's common random-number generator interface and factories.
 *
 * Calling code can use {@link RandomGenerator} without depending on a
 * particular algorithm. A {@link RandomGeneratorFactory} can select a named
 * algorithm and create a generator with a seed when reproducible output is
 * needed.
 */
class Main {
    public static void main(String[] args) {
        // Code can use the common interface without depending on one algorithm.
        RandomGenerator random = RandomGenerator.getDefault();

        // A factory selects a specific algorithm; the seed makes its sequence reproducible.
        RandomGenerator seeded = RandomGeneratorFactory
                .of("L64X128MixRandom")
                .create(42);
        System.out.println("Random value: " + random.nextInt(1, 7));
        System.out.println("Seeded value: " + seeded.nextInt(1, 7));
    }
}
