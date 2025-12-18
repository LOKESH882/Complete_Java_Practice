package functional;


	@FunctionalInterface
	interface Printer {
	    void print(String text);
	}

	public class PrinterExample {
	    public static void main(String[] args) {
	        Printer p = msg -> System.out.println(msg);
	        p.print("Printing text!");
	    }
	}

