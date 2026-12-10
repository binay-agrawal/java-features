/**
 * Demonstrates statements that validate constructor arguments before
 * delegating to a superclass constructor.
 *
 * The early statement uses only the constructor parameter; it does not access
 * the not-yet-initialized object. The explicit {@code super} call then
 * initializes the inherited state with the validated value.
 */
class Main {
    /** Stores the name initialized by a constructor in the inheritance chain. */
    static class Resource {
        private final String name;

        Resource(String name) {
            this.name = name;
        }

        String name() {
            return name;
        }
    }

    /** Validates its input before passing it to {@link Resource}'s constructor. */
    static class NamedResource extends Resource {
        NamedResource(String name) {
            // Flexible constructor bodies allow safe argument checks before the superclass call.
            if (name == null || name.isBlank()) {
                throw new IllegalArgumentException("name must not be blank");
            }
            super(name);
        }
    }

    public static void main(String[] args) {
        System.out.println(new NamedResource("lesson-notes").name());
    }
}
