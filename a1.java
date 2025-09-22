class Book {
    String title;
    String author;
    double price;

    public Book() {
        this.title = "";
        this.author = "";
        this.price = 0.0;
    }

    // Parameterized constructor
    public Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    public void displayDetails() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: " + price);
    }

    public static void main(String[] args) {
        Book defaultBook = new Book();
        System.out.println("Default Book Details:");
        defaultBook.displayDetails();

        Book paramBook = new Book("Java Programming", "John Doe", 499.99);
        System.out.println("\nParameterized Book Details:");
        paramBook.displayDetails();
    }
}
