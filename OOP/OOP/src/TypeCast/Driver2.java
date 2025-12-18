package TypeCast;

public class Driver2 {
	public static void main(String[] args) {
		Vehicle v=new Bike("Honda", 100000);
		System.out.println(v.brand);
//		System.out.println(v.price);
		
		Car c=(Car)v;
		
		Bike b=(Bike)v;
		System.out.println(b.brand);
		System.out.println(b.price);
		
		Vehicle v2=new Car("Tata",100000);
//		Car c=(Car)v2;
		System.out.println(c.brand);
		System.out.println(c.price);
		
	}
}
