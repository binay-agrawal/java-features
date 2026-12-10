/**
 * Demonstrates pattern matching for {@code instanceof}.
 *
 * The type test both verifies that the value is a {@link String} and declares
 * a correctly typed pattern variable. The variable is available only on the
 * branch where the match succeeds, including in the right side of the
 * short-circuiting {@code &&} condition.
 */
class Main {
    public static void main(String[] args) {
        Object value = "Java 17";

        // The type check and cast happen together; text is in scope on the true path.
        if (value instanceof String text && !text.isBlank()) {
            System.out.println("Text length: " + text.length());
        }
    }
}
