package encapsulation;

public class Employee extends Human {
	int e_id;
	
	public Employee(String name,int age,int e_id) {
		super(name,age);
		this.e_id = e_id;
	}
	
	public void PrintEmployee() {
		System.out.println(name);
		System.out.println(age);
		System.out.println(e_id);
	}
}
