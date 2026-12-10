// Type patterns in switch bind each matched shape; the sealed hierarchy enables exhaustiveness checks.
class Main {
    sealed interface Shape permits Circle, Rectangle {}
    record Circle(double radius) implements Shape {}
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
