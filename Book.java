public class Book {
    // Private instance variables (attributes)
    private String title;
    private String author;
    private double price;
    private int yearOfPublication;

    /**
     * Constructor to initialize the Book object with specific values.
     * 
     * @param title The title of the book.
     * @param author The author of the book.
     * @param price The price of the book.
     * @param yearOfPublication The year the book was published.
     */
    public Book(String title, String author, double price, int yearOfPublication) {
        this.title = title; // 'this' keyword distinguishes instance variable from parameter
        this.author = author;
        this.price = price;
        this.yearOfPublication = yearOfPublication;
    }

    // Optional: Getter methods to access the private variables from outside the class
    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public double getPrice() {
        return price;
    }

    public int getYearOfPublication() {
        return yearOfPublication;
    }

    // Optional: A toString method for easy printing of object details
    @Override
    public String toString() {
        return "Title: " + title + "\nAuthor: " + author + "\nPrice: $" + price + "\nYear: " + yearOfPublication;
    }

    // Main method to demonstrate usage
    public static void main(String[] args) {
        // Create a new Book object using the parameterized constructor
        Book myBook = new Book("The Hitchhiker's Guide to the Galaxy", "Douglas Adams", 12.99, 1979);

        // Print the details of the created book
        System.out.println(myBook.toString());
    }
}
 
    