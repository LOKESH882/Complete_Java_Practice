package numbers;

import java.util.Scanner;

public class Test {

	public static void main(String[] args) {
		System.out.println("Enter Two Values: ");
		Scanner sc = new Scanner(System.in);
		int a=sc.nextInt();
		int b= sc.nextInt();
		
		int small=a<b?a:b;
		int gcd=0,lcm=0;
		for( int i=1;i<=small/2;i++) {
			if(a%i==0&&b%i==0) {
				gcd=i;
			}
		}
		lcm=(a*b)/gcd;
		System.out.println(lcm);

	}

}
