package TypeCast;

public class Driver {
	public static void main(String[] args) {
	
			Animal myAnimal=new Cat();
//			myAnimal.makeSound();
//			myAnimal.fight();
			Cat myPet=(Cat)myAnimal;
//			myPet.fight();
		
			Animal mySecondAnimal=new Dog();
			Dog myPet2=(Dog)mySecondAnimal;
			myPet2.makeSound();
			myPet2.fight();
		
		
	}
}
