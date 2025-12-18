package patterns;

import java.util.Scanner;

public class Pattern44 {

	public static void main(String[] args) {
		System.out.println("Enter The No OF Rows: ");
		Scanner sc = new Scanner(System.in);
		int n=sc.nextInt();
		for(int i=1;i<=n;i++) {
			int x=i;
			for(int j=1;j<=i;j++) {
				System.out.print(x+" ");
				x=x+(n-j);
			}
			System.out.println();
		}
	}

}
