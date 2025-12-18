package string_Programs;

import java.util.Scanner;

public class Reverse {

	public static void main(String[] args) {
		System.out.println("Enter A String: ");
		Scanner sc = new Scanner(System.in);
		String str= sc.nextLine();
		char [] arr=str.toCharArray();
		
		for(int i=str.length()-1;i>=0;i--) {
			System.out.print(arr[i]);
		}

	}

}
