package patterns;

import java.util.Scanner;

public class Pattern41 {

	public static void main(String[] args) {
		System.out.println("Enter The No Of Rows:");
		Scanner sc =new Scanner(System.in);
		int n= sc.nextInt();
		int x=1;
		for(int i=1;i<=n;i++) {
				for(int j=1;j<=n-i;j++) {
					System.out.print(" ");
				}
				for(int j=1;j<=2*i-1;j++) {
					System.out.print(x);
				}
				x++;
				System.out.println();
			}
	}

}
