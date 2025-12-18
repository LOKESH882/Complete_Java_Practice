package functional;

@FunctionalInterface
interface HelloWorld {
    void sayHello();
}

public class HelloWorldExample {
    public static void main(String[] args) {
        HelloWorld hello = () -> System.out.println("Hello World!");
        hello.sayHello();
    }
}
