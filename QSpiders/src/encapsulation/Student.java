package encapsulation;

public class Student extends Human {
	double percentage;
	long aadhar;
	public Student(String name, int age, double percentage, long aadhar) {
		super(name, age);
		this.percentage = percentage;
		this.aadhar = aadhar;
	}
	
	public void PrintStudent() {
		System.out.println(name);
		System.out.println(age);
		System.out.println(percentage);
		System.out.println(aadhar);
	}
}
 

