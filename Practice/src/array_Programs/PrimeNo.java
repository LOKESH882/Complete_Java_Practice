package array_Programs;

import java.util.Scanner;

public class PrimeNo {

	public static void main(String[] args) {
		System.out.println("Enter the no: ");
		Scanner sc = new Scanner(System.in);
		int n= sc.nextInt();
		for(int i=2;i<=n/2;i++) {
			if(n%i==0) {
				System.out.println("Not A Prime...");
				return;
			}		
		}
		System.out.println("Prime No...");

	}

}
