package string_Programs;

import java.util.Scanner;

public class Pallindrome {

	public static void main(String[] args) {
		System.out.println("Enter A String: ");
		Scanner sc = new Scanner(System.in);
		String str= sc.nextLine();
		char [] arr=str.toCharArray();
		String rev="";
		for(int i=str.length()-1;i>=0;i--) {
			rev=rev+arr[i];
		}
		if(str.equals(rev)){
		System.out.println("Pallindrome");
		}
		else {
			System.out.println("Not A Pallindrome...");
		}
	}

}
