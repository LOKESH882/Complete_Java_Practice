package Polymorphism;

public class Runner {
	public static void main(String[] args) {
		Animal a=new Cat();
		a.makeSound();
		Animal a2=new Dog();
		a2.makeSound();
	}
}
