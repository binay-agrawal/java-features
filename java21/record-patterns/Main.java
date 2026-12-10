// Record patterns check a record's type and destructure its components in one step.
/**
 * Demonstrates nested record patterns in an {@code instanceof} match.
 *
 * The pattern verifies the outer {@code Segment} and both nested {@code Point}
 * records, then binds all four coordinates directly without chained accessor
 * calls or explicit casts.
 */
class Main {
    /** A pair of coordinates that can be unpacked by a record pattern. */
    record Point(int x, int y) {}

    /** A segment whose nested point components are matched together. */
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
