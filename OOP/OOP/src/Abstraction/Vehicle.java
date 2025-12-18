package Abstraction;

public abstract class Vehicle {
	String color;
	double price;
	
	
	Vehicle(String color, double price){
		this.color=color;
		this.price=price;
		
	}
}

class Bike extends Vehicle{
	Bike(String color,double price){
		super(color,price);
	}
}

class Main{
	public static void main(String[] args) {
		Bike b=new Bike("Black",750000);
		System.out.println(b.color);
		System.out.println(b.price);
		}
	

	
}