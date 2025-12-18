package patterns;

import java.util.Scanner;

public class Pattern45 {

	public static void main(String[] args) {
		System.out.println("Enter The No Of Rows: ");
		Scanner sc = new Scanner(System.in);
		int n= sc.nextInt();
		for(int i=1;i<=n;i++) {
			int x=1;
				for(int j=1;j<=n-i;j++) {
					System.out.print(" ");
				}
				for(int j=1;j<=2*i-1;j++) {
					if(j%2==1) {
					System.out.print(x);
					x++;
					}
					else {
						System.out.print("*");
					}
				}
				
				System.out.println();
			}
	}
}
