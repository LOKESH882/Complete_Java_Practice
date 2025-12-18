package patterns;

import java.util.Scanner;

public class Pattern25 {

	public static void main(String[] args) {
		System.out.println("Enter The No Of Rows: ");
		Scanner sc= new Scanner(System.in);
		int n= sc.nextInt();
		for(int i=n;i>=1;i--) {
			int x=n;
			for(int j=i;j>=1;j--) {
				System.out.print(x+" ");
				x--;
			}
			System.out.println();
		}

	}

}
