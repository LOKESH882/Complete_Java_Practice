package Abstraction;

public abstract class Parent {
	public void carLoan() {
		System.out.println("Car load paid by Parent");
	}
	public abstract void homeLoan();
	
	public abstract void goldLoan();
}

 abstract class Ramu extends Parent{
	@Override
	public void goldLoan() {
		System.out.println("Gold loan paid by Ramu immediate Child of parent");
		
	}
	
}

class Kshitij extends Ramu{
	
	public void homeLoan() {
		System.out.println("Home loan paid by Raju's Child Kshitij");
		
	}
}

class Performer{
	public static void main(String[] args) {
		Parent p=new Kshitij();
		p.carLoan();
		p.homeLoan();
		p.goldLoan();
		
	
	}
}


