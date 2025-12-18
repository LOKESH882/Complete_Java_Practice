package numbers_Test;
import java.util.Scanner;
public class GoodOrBad {
	public static void main(String[] args) {
		System.out.println("Enter A number: ");
		Scanner sc = new Scanner(System.in);
		int n= sc.nextInt();
		if(isGoodBad(n)) {
			System.out.println("Good");
		}else {
			System.out.println("Bad");
		}
	}
	public static boolean isGoodBad(int n) {
		int ecount=0,ocount=0;
		while(n!=0) {
			int r= n%10;
			if(r%2==0) {
				ecount++;
			}else
				ocount++;
			n=n/10;
		}
		return ecount==ocount;
	}
}
