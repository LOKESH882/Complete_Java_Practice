package numbers;

import java.util.Scanner;

public class ConuntDigit {

	public static void main(String[] args) {
	System.out.println("Enter A Number:");	
	Scanner sc = new Scanner(System.in);
	int n=sc.nextInt();
	System.out.println(count(n));
	}
	
	public static int count(int n) {
		int count=0;
		while(n!=0) {
			int r=n%10;
			count++;
			n=n/10;
		}
		return count;
	}

}
