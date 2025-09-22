class Book {
    String title;
    String author;
    double price;
    boolean isAvailable;

    // Parameterized constructor
    public Book(String title, String author, double price, boolean isAvailable) {
        this.title = title;
        this.author = author;
        this.price = price;
        this.isAvailable = isAvailable;
    }

    public void borrowBook() {
        if (isAvailable) {
            isAvailable = false;
            System.out.println("You have successfully borrowed \"" + title + "\".");
        } else {
            System.out.println("Sorry, \"" + title + "\" is currently not available.");
        }
    }

    public void displayBook() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: " + price);
        System.out.println("Availability: " + (isAvailable ? "Available" : "Not Available"));
    }

    public static void main(String[] args) {
        Book book1 = new Book("Java Programming", "John Doe", 499.99, true);

        System.out.println("Book Details:");
        book1.displayBook();

        System.out.println("\nAttempting to borrow the book:");
        book1.borrowBook();

        System.out.println("\nBook Details After Borrowing:");
        book1.displayBook();
    }
}
