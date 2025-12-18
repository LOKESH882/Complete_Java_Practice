package array_Programs;

import java.util.Scanner;

public class PallindromeNo {

	public static void main(String[] args) {
		System.out.println("Enter The Number: ");
		Scanner  sc = new Scanner(System.in);
		int num = sc.nextInt();
		int n=num;
		int rev=0;
		if(num!=0) {
			
			while(num!=0) {
				int temp = num%10;
				rev= rev*10+temp;
				num=num/10;
			}
			
		}
		if(n==rev) {
			System.out.println("Pallindrome...");
		}else {
			System.out.println("Not A Pallindrome...");
		}

	}

}
