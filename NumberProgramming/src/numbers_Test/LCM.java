package numbers_Test;

import java.util.Scanner;

public class LCM {

	public static void main(String[] args) {
		System.out.println("Enter 2 Numbers: ");
		Scanner sc = new Scanner(System.in);
		int a= sc.nextInt();
		int b= sc.nextInt();
		System.out.println("LCM Is : "+lcm(a,b));

	}
	
	public static int gcd(int a,int b) {
		int gcd=0;
		int small=a<b?a:b;
		for(int i=1;i<=small/2;i++) {
			if(a%i==0 && b%i==0) {
			gcd=i;
			}
		}
		return gcd;
	}
	
	public static int lcm(int a,int b) {
		int gcd=gcd(a,b);
		int lcm=(a*b)/gcd;
		return lcm;
	}

}
