package toString;

public class Movie {
    String name;
    String genre;
    double rating;

    public Movie(String name, String genre, double rating) {
        this.name = name;
        this.genre = genre;
        this.rating = rating;
    }

    @Override
    public String toString() {
        return "Movie [name=" + name + ", genre=" + genre + ", rating=" + rating + "]";
    }

    public static void main(String[] args) {
        Movie m1 = new Movie("Inception", "Sci-Fi", 8.8);
        System.out.println(m1);
    }
}