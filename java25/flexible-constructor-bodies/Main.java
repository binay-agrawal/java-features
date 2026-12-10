/**
 * Flexible constructor bodies allow restricted statements before an explicit
 * {@code this(...)} or {@code super(...)} invocation.
 *
 * This enables validation and preparation before constructor delegation,
 * while rules prevent access to the object while it is not yet initialized.
 * The explicit constructor invocation still runs before the remainder of the
 * constructor body.
 *
 * A practical use case is validating or normalizing constructor arguments
 * before passing them to a superclass, so invalid input is rejected before
 * inherited state is initialized.
 */
class Main {
    static class Resource {
        private final String name;

        Resource(String name) {
            this.name = name;
        }

        String name() {
            return name;
        }
    }

    static class NamedResource extends Resource {
        NamedResource(String name) {
            // Constructor parameters can be checked before invoking the superclass constructor.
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
