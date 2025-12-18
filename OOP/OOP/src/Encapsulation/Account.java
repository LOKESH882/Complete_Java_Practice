package Encapsulation;

public class Account {
	String name;
	int id;
	private int password;
	public Account(String name, int id) {
		this.name=name;
		this.id=id;
		
	}
	public int getPassword() {
		return password;
	}
	public void setPassword(int password) {
		this.password=password;
	}
	public void printData() {
		System.out.println(" Name is " +name);
		System.out.println("accound id is " + id);
		System.out.println("password is " + password);
	}
	
}
