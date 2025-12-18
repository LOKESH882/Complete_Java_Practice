package encapsulation;

public class HumanDriver {

	public static void main(String[] args) {
		Employee e = new Employee("Lokesh", 21, 1);
		e.PrintEmployee();
		
		System.out.println("=========================");
		Student s = new Student("Darshan", 22, 67.60, 1234567890);
		s.PrintStudent();

	}

}
