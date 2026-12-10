// Record patterns check a record's type and destructure its components in one step.
class Main {
    record Point(int x, int y) {}
    record Segment(Point start, Point end) {}

    public static void main(String[] args) {
        Object shape = new Segment(new Point(2, 3), new Point(8, 9));

        // Nested patterns unpack both Point records while matching the Segment.
        if (shape instanceof Segment(Point(var startX, var startY),
                                     Point(var endX, var endY))) {
            System.out.printf("From (%d, %d) to (%d, %d)%n",
                    startX, startY, endX, endY);
        }
    }
}
