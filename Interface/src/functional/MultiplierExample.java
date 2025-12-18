package functional;

@FunctionalInterface
interface Multiplier {
    int multiply(int a, int b);
}

public class MultiplierExample {
    public static void main(String[] args) {
        Multiplier mul = (a, b) -> a * b;
        System.out.println(mul.multiply(5, 6));
    }
}

