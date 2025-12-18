package Inheritance;

public class Executor {
	public static void main(String[] args) {
		Person p=new Person("Yash",23);
		Employee e=new Employee("Ram",22,1001);
		Manager m=new Manager("SHam",26);
		m.mngId=10001;
		m.printManager();
		
		
	}

}
