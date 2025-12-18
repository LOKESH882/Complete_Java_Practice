package numbers_Test;

import java.util.Scanner;

public class DecimalToBinary {

	public static void main(String[] args) {
		System.out.println("Enter A number:");
		Scanner sc= new Scanner(System.in);
		int n = sc.nextInt();
		String bin="";
		
		do {
			int r=n%2;
			bin=r+bin;
			n=n/2;
		}while(n!=0);
		System.out.println(bin);
	}

}
