package patterns;

import java.util.Scanner;

public class Pattern36B {

	public static void main(String[] args) {
		System.out.println("Enter The No Of Rows:");
		Scanner sc = new Scanner(System.in);
		int n=sc.nextInt();
		
		for(int i=1;i<=n;i++) {
			int x=i;
			for(int j=1;j<=n-i;j++) {
				System.out.print(" ");
			}
			for(int j=1;j<=i;j++) {
				System.out.print(x);
				x--;
			}
			System.out.println();
		}

	}

}
