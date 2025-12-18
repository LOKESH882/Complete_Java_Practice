package numbers;

import java.util.Scanner;

public class ascending3no {

	public static void main(String[] args) {
		System.out.println("Enter Three Numbers:-");
		Scanner sc = new Scanner(System.in);
		int n1=sc.nextInt();
		int n2=sc.nextInt();
		int n3=sc.nextInt();
		
		int big = (n1>n2)?n1:n2;
		big=(big>n3)?big:n3;
		
		int small =(n1<n2)?n1:n2;
		small =(small<n3)?small:n3;
		 
		int mid = (n1+n2+n3)-(big+small);
		System.out.println(small);
		System.out.println(mid);
		System.out.println(big);

	}

}
