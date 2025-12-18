package Inheritance;

 class India extends Country{
	long population;
	int states;
	
	public India(String name, int code, long population, int states) {
		this.name=name;
		this.code=code;
		this.population=population;
		this.states=states;
	}
	
	
	public void printIndia() {
		System.out.println("Name of the country is "+name);
		System.out.println("Code of the "+ name + " is "+code);
		System.out.println("Population of the " +name +" is "+population);
		System.out.println("Number of the states in "+name + " is "+states);
	}
}
