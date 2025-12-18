package patterns;

import java.util.Scanner;

public class Pattern48 {

	public static void main(String[] args) {
		System.out.println("Enter The No OF Rows: ");
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int sp=n/2;
		int st=1;
		
		for(int i=1;i<=n;i++) {
			for(int j=1;j<=sp;j++) {
			System.out.print("  ");
			}
			for(int j=1;j<=st;j++) {
				if(j==1||j==st) {
				System.out.print("* ");
				}else {
					System.out.print("  ");
				}
			}
			if(i<=n/2) {
				sp--;
				st=st+2;
			}else {
				sp++;
				st=st-2;
			}
			System.out.println();
		}

	}

}
