// Type patterns in switch bind each matched shape; the sealed hierarchy enables exhaustiveness checks.
/**
 * Demonstrates pattern matching and guarded cases in a switch expression.
 *
 * Each case tests a shape's runtime type and binds it to a typed variable. The
 * {@code when} guard distinguishes squares from other rectangles, while the
 * sealed hierarchy lets the compiler verify that all shape types are covered.
 */
class Main {
    /** Closing the hierarchy allows the switch expression to be exhaustive. */
    sealed interface Shape permits Circle, Rectangle {}

    /** Circle case data used by the pattern-matching switch. */
    record Circle(double radius) implements Shape {}

    /** Rectangle case data, also used to demonstrate a guarded square case. */
    record Rectangle(double width, double height) implements Shape {}

    static double area(Shape shape) {
        return switch (shape) {
            case Circle circle -> Math.PI * circle.radius() * circle.radius();
            // A when guard refines a type pattern for the square-specific case.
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
