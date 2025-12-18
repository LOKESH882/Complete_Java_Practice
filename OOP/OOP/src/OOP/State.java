package OOP;

public class State {
	String name;
	int code;
	String language;
	
	
	State(){
		System.out.println("no-arg constructor");
	}
	State(String name){
		this.name=name;
	}
	State(String name, int code){
		this.name=name;
		this.code=code;
	}
	State(String name, int code, String language){
		this.name=name;
		this.code=code;
		this.language=language;
	}
	public void printState() {
		System.out.println("Name of the state is " + name);
		System.out.println("Code of the state is "+code);
		System.out.println("Primary language of the state is "+language);
		System.out.println("------------------------------------------");
		
	}
}
