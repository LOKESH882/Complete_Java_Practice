package Abstraction;

public class Child implements Members{
	
	public void m3() {
		System.out.println("Abstract method implementation!");
	}
//	public  void m2() {
//		System.out.println("Default in child!");
//	}
	
	public static void main(String[] args) {
		System.out.println(Members.a);
		Members.m4();
		Members m=new Child();
		m.m2();
		m.m3();
	}

}
