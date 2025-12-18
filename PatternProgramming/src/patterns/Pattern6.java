package patterns;

import java.util.Scanner;

public class Pattern6 {

	public static void main(String[] args) {
		System.out.println("Enter The No Of Rows: ");
		Scanner sc = new Scanner(System.in);
		char c= sc.next().charAt(0);
		
		for(char i='a';i<=c;i++) {
			for(char j='a';j<=c;j++) {
				System.out.print(i+" ");
			}
			System.out.println();
		}

	}

}
