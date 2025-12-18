package numbers_Test;

import java.util.Scanner;

public class FibonacciSeries1 {

	public static void main(String[] args) {
		System.out.println("Enter A Number: ");
		Scanner sc= new Scanner(System.in);
		int num=sc.nextInt();
		int f1=0;
		int f2=1;
		while(f1<=num) {
			System.out.println(f1);
			int f3=f1+f2;
			f1=f2;
			f2=f3;
		}

	}

}
