package numbers_Test;

import java.util.Scanner;

public class countPrimeDigit {

	public static void main(String[] args) {
		System.out.println("Enter A number: ");
		Scanner sc = new Scanner(System.in);
		int n= sc.nextInt();
		
		while(n!=0) {
			int r=n%10;
//			int count=0;
//			for(int i=1;i<=r;i++)
//			{
//				if(r%i==0) {
//					count++;
//				}
//			}
//			if(count==2) {
//				System.out.println(r);
//			}
			if(r==2||r==3||r==5||r==7) {
				System.out.println(r);
			}
			n=n/10;
		}
	}

}
