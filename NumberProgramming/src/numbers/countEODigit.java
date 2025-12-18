package numbers;
import java.util.Scanner;
public class countEODigit {
	public static void main(String[] args) {
		System.out.println("Enter A Number: ");
		Scanner sc = new Scanner(System.in);
		int n= sc.nextInt();
		int evencount=0;
		int oddcount=0;
		while(n!=0) {
			int r= n%10;
			if(r%2==0) {
				evencount++;
			}
			else {
				oddcount++;
			}
			n=n/10;
		}
		System.out.println("Even Digits:"+evencount);
		System.out.println("Odd Digits:"+oddcount);
	}
}
