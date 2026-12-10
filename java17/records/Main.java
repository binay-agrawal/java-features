/**
 * Records are nominal data classes whose component list defines their state.
 *
 * The compiler derives the canonical constructor, component accessors,
 * {@code equals}, {@code hashCode}, and {@code toString} from that state.
 * Record classes are implicitly final and cannot extend another class; their
 * immutability is shallow when a component refers to a mutable object.
 *
 * Records fit value-oriented data such as coordinates, query results, or
 * request objects, where the fields define the value and generated equality
 * is more useful than object identity.
 */
class Main {
    // The record header declares the state from which standard members are derived.
    record Book(String title, String author) {}

    public static void main(String[] args) {
        Book book = new Book("The Dispossessed", "Ursula K. Le Guin");

        System.out.println(book.title() + " by " + book.author());
        System.out.println(book);
    }
}
