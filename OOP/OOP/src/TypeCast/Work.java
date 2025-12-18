package TypeCast;

public class Work {
	public static void main(String[] args) {
		
	

	
	Person person=new Employee("Ram" ,23,1001);
	Employee e=(Employee)person;
	e.doWork();
	
}
}
