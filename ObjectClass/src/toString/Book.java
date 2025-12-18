package toString;

public class Book {
    String title;
    String author;
    double price;

    public Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    @Override
    public String toString() {
        return "Book [title=" + title + ", author=" + author + ", price=" + price + "]";
    }

    public static void main(String[] args) {
        Book b1 = new Book("Java Basics", "James Gosling", 499.99);
        System.out.println(b1);
    }
}