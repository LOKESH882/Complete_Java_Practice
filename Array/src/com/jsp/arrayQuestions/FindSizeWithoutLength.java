package com.jsp.arrayQuestions;

public class FindSizeWithoutLength {

	public static void main(String[] args) {
		int arr [] = {10,20,30,40,50};
		System.out.println("Length: "+lengthOfArray(arr));
	}
	public static int lengthOfArray(int[]arr) {
		int count=0;
		for(int a:arr) {
			count++;	
		}
		return count;
	}

}
