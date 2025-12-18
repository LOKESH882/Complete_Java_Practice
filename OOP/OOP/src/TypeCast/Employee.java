package TypeCast;

public class Employee extends Person{
	double phoneNumber;
	
	Employee(String name, int age, double contact){
		super(name,age);
		this.phoneNumber=contact;
	}
	public void doWork() {
		System.out.println("Employee "+name +" is doing work!");
	}
}
