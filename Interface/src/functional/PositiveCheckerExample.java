package functional;

@FunctionalInterface
interface PositiveChecker {
    boolean isPositive(int num);
}

public class PositiveCheckerExample {
    public static void main(String[] args) {
        PositiveChecker check = n -> n > 0;
        System.out.println(check.isPositive(-3)); // false
    }
}
