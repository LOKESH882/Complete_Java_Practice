package equals;

public class Computer {
	int id;
	String name;
	double price;
	
	Computer (int id,String name,double price){
		this.id=id;
		this.name=name;
		this.price=price;
	}
	
	@Override
	public boolean equals(Object obj) {
		if(this==obj)
			return true;
		
		if(obj==null)
			return false;
		
		if(getClass()!=obj.getClass())
			return false;
		
		Computer c=(Computer)obj;
		
		return id==c.id && name.equals(c.name) && price==c.price;
	}
}
