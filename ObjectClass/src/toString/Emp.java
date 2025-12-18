package toString;

public class Emp {
	int id;
	String name;
	double salary;
	
	public Emp(int id, String name, double saalary) {
		this.id = id;
		this.name = name;
		this.salary = saalary;
	}

	@Override
	public String toString() {
		return "Emp [id=" + id + ", name=" + name + ", salary=" + salary + "]";
	}

	public static void main(String[] args) {
		Emp e = new Emp (101,"ram",5000);
		System.out.println(e);
		Emp e2 = new Emp (102,"ram",5000);
		System.out.println(e);
		
	}
}
