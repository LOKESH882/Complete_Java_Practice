package TypeCast;

public class Person {
	String name;
	int age;
	
	Person(String name, int age){
		this.name=name;
		this.age=age;
	}
	
	public void doWork() {
		System.out.println("Person "+name+ " is working");
	}
}
