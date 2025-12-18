package functional;

@FunctionalInterface
interface Greeter {
    void greet(String name);
}

public class GreeterExample {
    public static void main(String[] args) {
        Greeter greet = name -> System.out.println("Hi " + name);
        greet.greet("Lokesh");
    }
}
