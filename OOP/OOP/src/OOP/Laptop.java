package OOP;

public class Laptop {
	String brand;
	String processor;
	int price;
	
	public void details() {
		System.out.println("Brand = " + brand);
		System.out.println("Processor = " + processor);

		System.out.println("Price = " + price);

	}
	
	public static void main(String[] args) {
		System.out.println("First Laptop");

		Laptop a=new Laptop();
		a.brand="HP";
		a.processor="Ryzen_5";
		a.price=62000;
		a.details();
		System.out.println("Second Laptop");
		Laptop b=new Laptop();
		b.brand="Asus";
		b.processor="Intel_7";
		b.price=65000;
		b.details();
	}
}
