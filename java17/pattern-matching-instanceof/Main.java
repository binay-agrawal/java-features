/**
 * Pattern matching for {@code instanceof} combines a type test with binding
 * the matched value to a variable of that type.
 *
 * The pattern variable is flow-scoped: it is available only where Java can
 * determine that the type test succeeded. This includes the right operand of
 * {@code &&}, which is evaluated only when the left operand is true.
 *
 * This is useful when processing heterogeneous values, such as decoding
 * external input or handling a message that may arrive as different types,
 * without repeating casts after each type check.
 */
class Main {
    public static void main(String[] args) {
        Object value = "Java 17";

        // The type test and variable binding happen together.
        if (value instanceof String text && !text.isBlank()) {
            System.out.println("Text length: " + text.length());
        }
    }
}
