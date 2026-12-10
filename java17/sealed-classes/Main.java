// Sealed types restrict inheritance; only the types in permits may implement Shape.
/**
 * Demonstrates a closed type hierarchy using a sealed interface.
 *
 * A sealed type names its permitted direct subtypes, so the set of shapes is
 * controlled here instead of being open to implementations anywhere.
 */
class Main {
    /** Lists the only direct implementations allowed for this shape hierarchy. */
    sealed interface Shape permits Circle, Rectangle {}

    /** One permitted shape subtype, carrying its radius as record state. */
    record Circle(double radius) implements Shape {}

    /** Another permitted subtype, carrying its width and height as record state. */
    record Rectangle(double width, double height) implements Shape {}

    public static void main(String[] args) {
        Shape shape = new Circle(3);
        System.out.println("Allowed shape: " + shape);
    }
}
