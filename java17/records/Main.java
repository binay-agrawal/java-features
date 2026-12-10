/**
 * Demonstrates a record as a concise immutable data carrier.
 *
 * The components in a record header define its state and cause Java to
 * generate a canonical constructor, accessors, and value-based methods such
 * as {@code equals}, {@code hashCode}, and {@code toString}.
 */
class Main {
    // The header declares the record's state and generates its constructor and accessors.
    /** A book whose title and author are the complete record state. */
    record Book(String title, String author) {}

    public static void main(String[] args) {
        Book book = new Book("The Dispossessed", "Ursula K. Le Guin");

        System.out.println(book.title() + " by " + book.author());
        System.out.println(book);
    }
}
