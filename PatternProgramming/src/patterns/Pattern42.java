package patterns;

import java.util.Scanner;

public class Pattern42 {

	public static void main(String[] args) {
		System.out.println("Enter The No Of Rows:");
		Scanner sc =new Scanner(System.in);
		int n= sc.nextInt();
		int x=n;
		for(int i=n;i>=1;i--) {
				for(int j=1;j<=n-i;j++) {
					System.out.print(" ");
				}
				for(int j=1;j<=2*i-1;j++) {
					System.out.print(x);
				}
				x--;
				System.out.println();
			}

	}

}
