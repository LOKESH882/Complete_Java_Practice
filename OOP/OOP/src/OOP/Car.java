package OOP;

public class Car{
	
	Engine e=new Engine();
	
	public void startCar() {
		e.startEngine();
		System.out.println("Car is starting");
	}
	
}
