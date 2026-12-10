/**
 * Record patterns match record values and bind their components directly.
 *
 * A record pattern checks the record type while deconstructing its components.
 * Nested record patterns compose this operation for records containing other
 * records, and can be used in pattern-matching {@code instanceof} expressions
 * and {@code switch} labels.
 *
 * A common use case is extracting fields from structured values, such as
 * coordinates, syntax trees, or nested event records, while dispatching on
 * their shape.
 */
class Main {
    record Point(int x, int y) {}
    record Segment(Point start, Point end) {}

    public static void main(String[] args) {
        Object shape = new Segment(new Point(2, 3), new Point(8, 9));

        // Nested patterns recursively match the components of a record.
        if (shape instanceof Segment(Point(var startX, var startY), Point(var endX, var endY))) {
            System.out.printf("From (%d, %d) to (%d, %d)%n",
                    startX, startY, endX, endY);
        }

        if (shape instanceof Segment(Point start, Point end)) {
            System.out.printf("From (%d, %d) to (%d, %d)%n",
                    start.x(), start.y(), end.x(), end.y());
        }

        if (shape instanceof Segment seg) {
            System.out.printf("From (%d, %d) to (%d, %d)%n",
                    seg.start().x(), seg.start().y(), seg.end().x(), seg.end().y());
        }
    }
}
