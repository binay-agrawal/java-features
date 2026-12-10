class Main {
    // The header declares the record's state and generates its constructor and accessors.
    record Book(String title, String author) {}

    public static void main(String[] args) {
        Book book = new Book("The Dispossessed", "Ursula K. Le Guin");

        System.out.println(book.title() + " by " + book.author());
        System.out.println(book);
    }
}
