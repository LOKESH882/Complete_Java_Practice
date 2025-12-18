package patterns;

import java.util.Scanner;

public class Pattern46 {

	public static void main(String[] args) {
		System.out.println("Enter The no of rows: ");
		Scanner sc = new Scanner(System.in);
		int n=sc.nextInt();
		int st=1;
		int sp=n/2;
		
		for(int i=1;i<=n;i++) {
			for(int j=1;j<=sp;j++) {
				System.out.print("  ");
			}
			for(int j=1;j<=st;j++) {
				System.out.print("* ");
			}
			if(i<=n/2) {
				sp--;
				st+=2;
			}
			else {
				st-=2;
				sp++;
			}
			System.out.println();
		}

	}

}
