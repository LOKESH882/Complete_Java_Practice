package array_Programs;

import java.util.Scanner;

public class fibonacci_Series {

	public static void main(String[] args) {
		System.out.println("Enter The No: ");
		Scanner sc = new Scanner(System.in);
		int n= sc.nextInt();
		int a=0,b=1;
		System.out.println(a);
		System.out.println(b);
		for(int i=1;i<=n;i++) {
			int c= a+b;
			System.out.println(c);
			a=b;
			b=c;
		}

	}

}
