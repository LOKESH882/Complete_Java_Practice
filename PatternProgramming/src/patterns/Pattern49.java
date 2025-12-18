package patterns;

import java.util.Scanner;

public class Pattern49 {

	public static void main(String[] args) {
		System.out.println("Enter The No OF Rows: ");
		Scanner sc = new Scanner(System.in);
		int n=sc.nextInt();
		int st=1;
		int sp=n/2;
		int x=1;
		for(int i=1;i<=n;i++) {
			for(int j=1;j<=sp;j++) {
				System.out.print(" ");
			}
			
			for(int j=1;j<=st;j++) {
				
				if(x%2==0) {
				System.out.print(0);
				}else {
					System.out.print(1);
				}
				x++;
			}
			if(i<=n/2) {
				sp--;
				st=st+2;
			}else {
				sp++;
				st-=2;
			}
			System.out.println();
		}

	}

}
