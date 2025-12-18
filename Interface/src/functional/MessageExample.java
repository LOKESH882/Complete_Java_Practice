package functional;

@FunctionalInterface
interface MessageProvider {
    String getMessage();
}

public class MessageExample {
    public static void main(String[] args) {
        MessageProvider msg = () -> "Good Morning!";
        System.out.println(msg.getMessage());
    }
}
