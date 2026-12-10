/**
 * Sealed classes and interfaces restrict which types may directly extend or
 * implement them.
 *
 * The {@code permits} clause names the allowed direct subtypes. Each subtype
 * must then declare whether inheritance stops there ({@code final}), continues
 * through another sealed type, or is unrestricted ({@code non-sealed}).
 *
 * A typical use case is a domain model with a fixed set of variants, such as
 * payment methods or syntax-tree nodes, where APIs should reject unknown
 * implementations and switches can handle every permitted variant.
 */
class Main {
    /** A sealed interface lists its permitted direct implementations. */
    sealed interface Shape permits Circle, Rectangle {}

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

    public static void main(String[] args) {
        Shape shape = new Circle(3);
        System.out.println("Allowed shape: " + shape.getClass().getSimpleName());
    }
}
