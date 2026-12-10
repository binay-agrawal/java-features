/**
 * Demonstrates a scoped value carrying immutable context through method calls.
 *
 * A binding created with {@code ScopedValue.where(...)} is available to the
 * operation and its callees, then ends when that operation returns. Unlike a
 * mutable thread-local, the scoped value is not set and cleared manually.
 */
class Main {
    // A scoped value carries immutable context through a bounded call chain.
    private static final ScopedValue<String> USER = ScopedValue.newInstance();

    public static void main(String[] args) {
        System.out.println("Bound before request: " + USER.isBound());
        // The binding is active only while this operation and its callees run.
        ScopedValue.where(USER, "Ada").run(Main::handleRequest);
        System.out.println("Bound after request: " + USER.isBound());
    }

    private static void handleRequest() {
        // The called method reads the value without receiving it as an argument.
        System.out.println("Handling request for " + USER.get());
    }
}
