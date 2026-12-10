import module java.base;

/**
 * A module import brings the public types from a module's exported packages
 * into scope.
 *
 * The {@code import module} declaration can replace multiple individual type
 * imports when an application uses types from many packages in the same
 * module. It does not expose types that the module does not export.
 *
 * This can be convenient in small tools or examples that use several public
 * APIs from one module; ordinary imports remain preferable when explicit,
 * narrow dependencies make a larger codebase clearer.
 */
class Main {
    public static void main(String[] args) {
        List<String> features = List.of("Module imports", "Scoped values");
        features.forEach(System.out::println);
    }
}
