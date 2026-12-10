// Sealed types restrict inheritance; only the types in permits may implement Shape.
class Main {
    sealed interface Shape permits Circle, Rectangle {}

    record Circle(double radius) implements Shape {}
    record Rectangle(double width, double height) implements Shape {}

    public static void main(String[] args) {
        Shape shape = new Circle(3);
        System.out.println("Allowed shape: " + shape);
    }
}
