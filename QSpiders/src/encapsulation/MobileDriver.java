package encapsulation;

public class MobileDriver {

	public static void main(String[] args) {
		Mobile m = new Mobile();
		m.setBrand("Vivo");
		m.setPrice(12000);
		System.out.println(m.getBrand());
		System.out.println(m.getPrice());

	}

}
