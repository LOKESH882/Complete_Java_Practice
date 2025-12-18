package numbers_Test;

import java.util.Scanner;

public class BinaryToDecimal {

	public static void main(String[] args) {
		System.out.println("Enter A Number: ");
		Scanner sc = new Scanner(System.in);
		int n=sc.nextInt();
		int sum=0;
		int a=1;
//		do {
//			int r=n%10;
//			sum=sum+r*a;
//			a=a*2;
//			n=n/10;
//		}while(n!=0);
		while(n!=0) {
			int r=n%10;
			sum=sum+r*a;
			n=n/10;
			a=a*2;
		}
System.out.println(sum);
	}

}
