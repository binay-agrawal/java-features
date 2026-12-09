// A record pattern checks the type and binds the components in one step.
class Main {
    record Point(int x, int y) {}
    record Segment(Point start, Point end) {}

    public static void main(String[] args) {
        Object shape = new Segment(new Point(2, 3), new Point(8, 9));

        if (shape instanceof Segment(Point(var startX, var startY),
                                     Point(var endX, var endY))) {
            System.out.printf("From (%d, %d) to (%d, %d)%n",
                    startX, startY, endX, endY);
        }
    }
}
