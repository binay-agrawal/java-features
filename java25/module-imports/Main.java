// Importing a module makes its exported packages available without package imports.
import module java.base;

class Main {
    public static void main(String[] args) {
        List<String> features = List.of("Module imports", "Scoped values");
        features.forEach(System.out::println);
    }
}
