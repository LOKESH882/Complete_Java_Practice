package equals;

public class ComputerDriver {

	public static void main(String[] args) {
		Computer s=new Computer(101,"hp",5000);
		Computer s1=new Computer(101,"hp",5000);
		
		
		
		System.out.println(s.equals(s1));

	}
}
