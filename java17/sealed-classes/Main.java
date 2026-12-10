/**
 * Sealed classes and interfaces restrict which types may directly extend or
 * implement them.
 *
 * The {@code permits} clause names the allowed direct subtypes. Each subtype
 * must then declare whether inheritance stops there ({@code final}), continues
 * through another sealed type, or is unrestricted ({@code non-sealed}).
 */
class Main {
    /** A sealed interface lists its permitted direct implementations. */
    sealed interface Shape permits Circle, Rectangle {}

    record Circle(double radius) implements Shape {}
    record Rectangle(double width, double height) implements Shape {}

    public static void main(String[] args) {
        Shape shape = new Circle(3);
        System.out.println("Allowed shape: " + shape);
    }
}
