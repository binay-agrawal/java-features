class Main {
    public static void main(String[] args) {
        Object value = "Java 17";

        // The type check and cast happen together; text is in scope on the true path.
        if (value instanceof String text && !text.isBlank()) {
            System.out.println("Text length: " + text.length());
        }
    }
}
