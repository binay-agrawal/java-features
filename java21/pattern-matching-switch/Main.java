/**
 * Pattern matching for {@code switch} lets case labels match values by type
 * and bind the matched value to a variable.
 * <p>
 * A {@code when} guard adds a boolean condition to a pattern. Switch
 * expressions over sealed hierarchies can be checked for exhaustiveness, so
 * the compiler can ensure every permitted subtype is handled.
 * <p>
 * This is useful for routing a closed set of messages or evaluating syntax
 * tree nodes: each case handles a type directly, and adding a new subtype
 * can surface any switches that need updating.
 */
class Main {
    /**
     * Sealed hierarchies provide a finite set of alternatives for exhaustiveness checks.
     */
    sealed interface Shape permits Circle, Rectangle {
    }

    static final class Circle implements Shape {
        private final double radius;

        Circle(double radius) {
            this.radius = radius;
        }

        double radius() {
            return radius;
        }
    }

    static final class Rectangle implements Shape {
        private final double width;
        private final double height;

        Rectangle(double width, double height) {
            this.width = width;
            this.height = height;
        }

        double width() {
            return width;
        }

        double height() {
            return height;
        }
    }

    static double area(Shape shape) {
        return switch (shape) {
            case Circle circle -> Math.PI * circle.radius() * circle.radius();
            // A guard refines a pattern by adding a condition to its match.
            case Rectangle rectangle when rectangle.width() == rectangle.height() -> Math.pow(rectangle.width(), 2);
            case Rectangle rectangle -> rectangle.width() * rectangle.height();
        };
    }

    public static void main(String[] args) {
        System.out.printf("Circle area: %.2f%n", area(new Circle(3)));
        System.out.printf("Square area: %.2f%n", area(new Rectangle(4, 4)));
        System.out.printf("Rectangle area: %.2f%n", area(new Rectangle(4, 6)));
    }
}
