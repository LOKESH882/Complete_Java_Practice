package numbers_Test;

import java.util.Scanner;

public class pallindromeNo {

	public static void main(String[] args) {
		System.out.println("Enter A Number:");
		Scanner sc = new Scanner(System.in);
		int n= sc.nextInt();
		int temp=n;
		int rev=0;
		while(n!=0) {
			int r=n%10;
			rev=r+rev*10;
			n=n/10;
		}
		if(rev==temp) {
			System.out.println("Pallindrome");
		}else
			System.out.println("Not Pallindrome");
		

	}

}
