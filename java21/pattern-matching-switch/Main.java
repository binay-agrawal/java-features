/**
 * Pattern matching for {@code switch} lets case labels match values by type
 * and bind the matched value to a variable.
 *
 * A {@code when} guard adds a boolean condition to a pattern. Switch
 * expressions over sealed hierarchies can be checked for exhaustiveness, so
 * the compiler can ensure every permitted subtype is handled.
 */
class Main {
    /** Sealed hierarchies provide a finite set of alternatives for exhaustiveness checks. */
    sealed interface Shape permits Circle, Rectangle {}

    record Circle(double radius) implements Shape {}
    record Rectangle(double width, double height) implements Shape {}

    static double area(Shape shape) {
        return switch (shape) {
            case Circle circle -> Math.PI * circle.radius() * circle.radius();
            // A guard refines a pattern by adding a condition to its match.
            case Rectangle rectangle when rectangle.width() == rectangle.height()
                    -> Math.pow(rectangle.width(), 2);
            case Rectangle rectangle -> rectangle.width() * rectangle.height();
        };
    }

    public static void main(String[] args) {
        System.out.printf("Circle area: %.2f%n", area(new Circle(3)));
        System.out.printf("Square area: %.2f%n", area(new Rectangle(4, 4)));
        System.out.printf("Rectangle area: %.2f%n", area(new Rectangle(4, 6)));
    }
}
