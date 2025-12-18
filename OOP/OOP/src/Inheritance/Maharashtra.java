package Inheritance;

class Maharashtra extends India{
	String sname;
	
	public Maharashtra(String sname,String name, int code, long population, int states) {
		super(name,code,population,states);
		this.sname=sname;
		
	}
	public void printMaharashtra() {
		System.out.println("Name of the country is "+name);
		System.out.println("Code of the "+ name + " is "+code);
		System.out.println("Population of the " +name +" is "+population);
		System.out.println("Number of the states in "+name + " is "+states);
		System.out.println("Name of the state is " + sname);
	}
}
