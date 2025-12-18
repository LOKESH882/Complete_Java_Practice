package OOP;

public class Boy {
	String name;
	private String gf;
	
	public String getGf() {
		return gf;
	}
	
	public void setGf(String gfname) {
		this.gf=gfname;
	}
	
	
	
	
	
	public static void main(String[] args) {
		Boy b1=new Boy();
		b1.name="Yash";
		b1.gf="Kasturi";
		System.out.println(b1.name);
		System.out.println(b1.gf);
	}
}
