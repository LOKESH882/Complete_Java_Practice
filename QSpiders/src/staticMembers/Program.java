package staticMembers;

public class Program {
	static int num =20;
	public static void main(String[] args) {
		EvenOdd.evenAndOdd(num);
		PrimeNumber.Prime(num);

	}

}

class EvenOdd{
	public static void evenAndOdd(int n) {
		if(n%2==0) {
			System.out.println(n +" Is Even.");
		}else {
			System.out.println(n+" Is Odd.");
		}
	}
}
class PrimeNumber{
	public static void Prime(int n) {
		for(int i=2;i<n/2;i++) {
			if(n%i==0) {
				System.out.println(n+ " is Not A Prime No.");
				return;
			}else {
				System.out.println(n+"is Prime No ");
			}
		}
	}

}
