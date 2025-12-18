package Inheritance;

public class Manager extends Person{
	int mngId;
	
	Manager(String name,int age){
		super(name,age);
		
	}
	
	public void printManager() {
		System.out.println(name);
		System.out.println(age);
		System.out.println(mngId);
	}
}
