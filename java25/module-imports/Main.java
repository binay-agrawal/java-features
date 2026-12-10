// Importing a module makes its exported packages available without package imports.
import module java.base;

/**
 * Demonstrates importing all exported packages from a named module.
 *
 * The module import makes public types from {@code java.base}, including
 * {@code List}, available without individual package import statements.
 */
class Main {
    public static void main(String[] args) {
        List<String> features = List.of("Module imports", "Scoped values");
        features.forEach(System.out::println);
    }
}
