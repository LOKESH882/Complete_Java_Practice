package com.jsp.arrayQuestions;

public class OddCountForeach {
	public static void main(String[] args) {
		int arr [] = {11,22,33,44,55};
		System.out.println("Odd Count: "+oddCount(arr));
	}
	public static int oddCount(int []arr) {
		int count=0;
		for(int i:arr) {
			if(i%2!=0) {
				count++;
			}
		}
		return count;
	}
}
