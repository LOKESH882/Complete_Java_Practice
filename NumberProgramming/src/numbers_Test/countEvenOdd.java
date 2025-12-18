package numbers_Test;

import java.util.Scanner;

public class countEvenOdd {

	public static void main(String[] args) {
		System.out.println("Enter A NUmber: ");
		Scanner sc = new Scanner(System.in);
		int n= sc.nextInt();
		int ecount=0,ocount=0;
		while(n!=0) {
			int r=n%10;
			if(r%2==0) {
				ecount++;
			}else {
				ocount++;
			}
			n=n/10;
		}
		System.out.println("Even Count: "+ecount);
		System.out.println("Odd Count: "+ocount);

	}

}
