package numbers;

import java.util.Scanner;

public class PallindromeNo {

	public static void main(String[] args) {
		System.out.println("Enter Number:-");
		Scanner sc = new Scanner(System.in);
		int num=sc.nextInt();
		int n=num;
		int res=0;
		while(n!=0) {
			int t = n%10;
			res=res*10+t;
			n=n/10;
		}
		if(num==res) {
			System.out.println("Pallindrome");
		}
		else {
			System.out.println("Not Pallindrome");
		}
		

	}

}
