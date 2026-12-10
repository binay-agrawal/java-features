/**
 * Scoped values provide a way to share immutable data with callees for a
 * bounded execution period.
 *
 * Bindings are established for a defined dynamic scope and are automatically
 * unavailable after that scope ends. This one-way sharing model is an
 * alternative to mutable thread-local state and integrates with structured
 * concurrency.
 */
class Main {
    // ScopedValue represents an immutable value that can be bound for a scope.
    private static final ScopedValue<String> USER = ScopedValue.newInstance();

    public static void main(String[] args) {
        System.out.println("Bound before request: " + USER.isBound());
        // where() establishes the value for the duration of the scoped operation.
        ScopedValue.where(USER, "Ada").run(Main::handleRequest);
        System.out.println("Bound after request: " + USER.isBound());
    }

    private static void handleRequest() {
        // get() reads the value while its binding is in scope.
        System.out.println("Handling request for " + USER.get());
    }
}
