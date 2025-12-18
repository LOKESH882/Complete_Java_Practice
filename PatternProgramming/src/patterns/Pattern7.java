package patterns;

import java.util.Scanner;

public class Pattern7 {

	public static void main(String[] args) {
		System.out.println("Enter The No Of Rows: ");
		Scanner sc = new Scanner(System.in);
		int n =sc.nextInt();
		
		for(int i=1;i<=n;i++) {
			for(char j=1;j<=n;j++) {
				System.out.print((char)(64+j)+" ");
			}
			System.out.println();
		}
	}

}
