package functional;

@FunctionalInterface
interface Adder {
    int add(int a, int b);
}

public class AdderExample {
    public static void main(String[] args) {
        Adder ad = (x, y) -> x + y;
        System.out.println(ad.add(4, 7));
    }
}
