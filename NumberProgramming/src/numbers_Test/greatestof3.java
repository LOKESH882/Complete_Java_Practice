package numbers_Test;

import java.util.Scanner;

public class greatestof3 {

	public static void main(String[] args) {
		System.out.println("Enter 3 Numbers: ");
		Scanner sc = new Scanner(System.in);
		int a=sc.nextInt();
		int b= sc.nextInt();
		int c= sc.nextInt();
		
		int great=a>b?a:b;
		great=great>c?great:c;
		
		System.out.println(great);
	}

}
