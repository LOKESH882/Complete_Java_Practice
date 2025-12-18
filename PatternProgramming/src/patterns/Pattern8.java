package patterns;

import java.util.Scanner;

public class Pattern8 {

	public static void main(String[] args) {
		int x=1;
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter no of Rows: ");
		int n=sc.nextInt();
		
		for(int i=1;i<=n;i++) {
			for(int j=1;j<=n;j++) {
				System.out.print((char)(64+x)+" ");
				x++;
			}
			System.out.println();
		}

	}

}
