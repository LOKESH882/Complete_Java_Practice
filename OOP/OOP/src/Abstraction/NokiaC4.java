package Abstraction;

public class NokiaC4 implements Nokia{
	@Override
	public void call() {
		System.out.println("Calling :");
		
	}
	
	public void addContact() {
		System.out.println("Adding contacts");
	}
	public void clickPictures() {
		System.out.println("Clicking pictures!");
	}
	
	public static void main(String[] args) {
		Nokia n=new NokiaC4();
		n.call();
		n.addContact();
		n.clickPictures();
		System.out.println("----------------");
		NokiaC4 n4=new NokiaC4();
		n4.call();
		n4.addContact();
		n4.clickPictures();
		System.out.println("-----------------");
		Mobile m=new NokiaC4();
		m.call();
		
		m.addContact();
		
		
	}
	
}
