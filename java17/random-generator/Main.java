import java.util.random.RandomGenerator;
import java.util.random.RandomGeneratorFactory;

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
