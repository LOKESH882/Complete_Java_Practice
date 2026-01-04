package equals;

class Book {
    String isbn;
    String title;
    double price;

    Book(String isbn, String title, double price) {
        this.isbn = isbn;
        this.title = title;
        this.price = price;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;

        if (obj == null)
            return false;

        if (getClass() != obj.getClass())
            return false;

        Book b = (Book) obj;

        return isbn.equals(b.isbn) && title.equals(b.title) && price == b.price;
    }
}

public class BookDriver {
    public static void main(String[] args) {
        Book b1 = new Book("978-3-16-148410-0", "Java Basics", 350.50);
        Book b2 = new Book("978-3-16-148410-0", "Advanced Java", 350.50);

        System.out.println(b1.equals(b2));  // false
    }
}
