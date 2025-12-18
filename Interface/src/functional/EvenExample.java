package functional;

@FunctionalInterface
interface EvenChecker {
    boolean isEven(int num);
}

public class EvenExample {
    public static void main(String[] args) {
        EvenChecker even = n -> n % 2 == 0;
        System.out.println(even.isEven(10)); // true
    }
}
