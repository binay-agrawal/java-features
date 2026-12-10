import java.util.random.RandomGenerator;
import java.util.random.RandomGeneratorFactory;

/**
 * Java's {@code java.util.random} API defines a common {@link RandomGenerator}
 * interface for random-number algorithms.
 *
 * Algorithms can be selected independently of code that consumes random
 * values. {@link RandomGeneratorFactory} provides access to named algorithms
 * and can create seeded generators for reproducible sequences.
 *
 * The API is useful for simulations, randomized testing, and games: callers
 * can inject or select an algorithm, while a fixed seed makes a failing
 * randomized test repeatable.
 */
class Main {
    public static void main(String[] args) {
        // The interface separates random-value generation from its algorithm.
        RandomGenerator random = RandomGenerator.getDefault();

        // A fixed seed reproduces the same sequence from the selected algorithm.
        RandomGenerator seeded = RandomGeneratorFactory
                .of("L64X128MixRandom")
                .create(42);
        System.out.println("Random value: " + random.nextInt(1, 7));
        System.out.println("Seeded value: " + seeded.nextInt(1, 7));
    }
}
