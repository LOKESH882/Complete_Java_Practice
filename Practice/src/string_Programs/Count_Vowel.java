package string_Programs;

import java.util.Scanner;

public class Count_Vowel {

	public static void main(String[] args) {
		System.out.println("Enter A String: ");
		Scanner sc = new Scanner(System.in);
		String str= sc.nextLine();
		char [] arr=str.toLowerCase().toCharArray();
		int count =0;
		for(int i=0;i<=str.length()-1;i++) {
			if(arr[i]=='a' ||arr[i]=='e' ||arr[i]=='i' ||arr[i]=='o' ||arr[i]=='u')
			 {
				count++;
			}
		}
		System.out.println("Count Of Vowel: "+count);

	}

}
