package OOP;

public class Marker {
	String brand;
	int price;
	String color;
	
	public void getDetails() {
		System.out.println("brand is " +brand);
		System.out.println("price is "+price);
		System.out.println("color is "+color);
		System.out.println("-----------------");
	}
	Marker(){
		System.out.println("no-arg");
	}
	Marker(String brand){
		this.brand=brand;
		
	}
	Marker(String brand, int price){
		this(brand);
		this.price=price;
		
	}
	Marker(String name, int price,String color){
		this(name,price);
		this.color=color;
	}
}
