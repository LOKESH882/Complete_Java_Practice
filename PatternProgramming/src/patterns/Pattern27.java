package patterns;

import java.util.Scanner;

public class Pattern27 {

	public static void main(String[] args) {
		System.out.println("Enter No Of Rows: ");
		Scanner sc = new Scanner(System.in);
		int n=sc.nextInt();
		for(int i=n;i>=1;i--) {
			for(int j=i;j>=1;j--) {
				System.out.print((char)(64+i));
			}
			System.out.println();
		}

	}

}
