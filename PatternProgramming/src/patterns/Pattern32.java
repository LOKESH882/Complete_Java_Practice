package patterns;

import java.util.Scanner;

public class Pattern32 {

	public static void main(String[] args) {
		System.out.println("Enter No Of Rows: ");
		Scanner sc = new Scanner(System.in);
		int n= sc.nextInt();
		for(int i=n;i>=1;i--) {
			for(int j=1;j<=n;j++) {
				if(j%2==0) {
					System.out.print("1 ");
				}else
				System.out.print("* ");
			}
			System.out.println();
		}

	}

}
