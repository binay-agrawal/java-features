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
