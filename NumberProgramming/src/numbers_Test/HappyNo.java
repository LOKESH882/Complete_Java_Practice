package numbers_Test;

import java.util.Scanner;

public class HappyNo {

	public static void main(String[] args) {
		System.out.println("Enter A number: ");
		Scanner sc= new Scanner(System.in);
		int n= sc.nextInt();
		while(n>9) {
		int sum=0;
		while(n!=0) {
			int r=n%10;
			sum=sum+r*r;
			n=n/10;
		}
		n=sum;
		}
		if(n==1||n==7) {
			System.out.println("Happy Number...");
		}
		else {
			System.out.println("not A happy Number...");
		}

	}

}
