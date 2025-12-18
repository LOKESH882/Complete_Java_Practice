package numbers;

import java.util.Scanner;

public class big3 {

	public static void main(String[] args) {
		System.out.println("Enter 3 Numbers : ");
		Scanner sc = new Scanner(System.in);
		int num1 = sc.nextInt();
		int num2 = sc.nextInt();
		int num3 = sc.nextInt();
		
		if(num1>num2 && num1>num3) {
			System.out.println(num1 + " Is Greater.");
		}
		else if(num2>num3) {
			System.out.println(num2 + " Is Greater.");
		}
		else {
			System.out.println(num3 + " Is Greater.");
		}
	}

}
