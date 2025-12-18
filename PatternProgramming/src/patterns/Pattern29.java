package patterns;

import java.util.Scanner;

public class Pattern29 {

	public static void main(String[] args) {
		System.out.println("Enter No Of Rows: ");
		Scanner sc = new Scanner(System.in);
		int n= sc.nextInt();
		int x=1;
		for(int i=n;i>=1;i--) {
			for(int j=1;j<=i;j++) {
				System.out.print((char)(64+x));
			}
			x++;
			System.out.println();
		}
	}

}
