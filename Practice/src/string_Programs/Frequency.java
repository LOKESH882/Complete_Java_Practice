package string_Programs;

import java.util.Scanner;

public class Frequency {

	public static void main(String[] args) {
		System.out.println("Enter A String: ");
		Scanner sc = new Scanner(System.in);
		String str= sc.nextLine();
		char [] arr=str.toLowerCase().toCharArray();
		boolean [] visited = new boolean[arr.length];
		for(int i=0;i<str.length();i++) {
			if (visited[i] == true) {
                continue; 
            }
			int count=1;
			for(int j=i+1;j<str.length();j++) {
				if(arr[i]==arr[j]) {
					count++;
					visited[j]=true;
				}
				
			}
			System.out.println(arr[i]+" :"+count);
		}

	}

}
