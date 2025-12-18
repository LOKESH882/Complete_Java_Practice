package functional;

@FunctionalInterface
interface SquareCalculator {
    int square(int a);
}

public class SquareExample {
    public static void main(String[] args) {
        SquareCalculator sq = x -> x * x;
        System.out.println(sq.square(9));
    }
}
