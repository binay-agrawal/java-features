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
            // Validate first; this statement does not access this or super.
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
