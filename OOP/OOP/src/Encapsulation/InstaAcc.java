package Encapsulation;



public class InstaAcc {
	String name;
	private int passWord;
	String userName;
	
	public int getPass() {
		return passWord;
	}
	
	public void setPass(int password) {
		this.passWord=password;
	}
	public void printInfo() {
		System.out.println(name);
		System.out.println(userName);
		System.out.println(passWord);

		
		
	}
}