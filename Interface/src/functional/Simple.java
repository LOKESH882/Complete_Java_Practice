package functional;

@FunctionalInterface
interface Message {
    void show();
}

public class Simple {
    public static void main(String[] args) {
        Message s = () -> System.out.println("Hello!");
        s.show(); 
    }
}
