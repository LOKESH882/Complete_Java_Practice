package OOP;

public class College {
	String name;
	String location;
	int placements;
	
	
	
	College(){
		System.out.println("No argument constructor");
	}
	College(String name){
		this.name=name;
	}
	College(String name, String location){
		this.name=name;
		this.location=location;
	}
	College(String name, String location , int placements){
		this.name=name;
		this.location=location;
		this.placements=placements;
	}
	public void getDetails() {
		System.out.println("College name is " + name);
		System.out.println("College is located at " + location);
		System.out.println("Placement record is " + placements);
		System.out.println("------------------------------------");
	}
	public static void main(String[] args) {
		College c1=new College();
		c1.getDetails();
		College c2=new College("Sandip Foundation");
		c2.getDetails();
		College c3=new College("Gokhale College", "Nashik");
		c3.getDetails();
		College c4=new College("KKwagh College","Nashik", 50);
		c4.getDetails();
	}
}
