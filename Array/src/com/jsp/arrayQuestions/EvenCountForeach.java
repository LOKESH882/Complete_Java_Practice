package com.jsp.arrayQuestions;

public class EvenCountForeach {
	public static void main(String[] args) {
		int arr [] = {11,22,33,44,55};
		System.out.println("Even Count: "+evenCount(arr));
	}
	public static int evenCount(int []arr) {
		int count=0;
		for(int i:arr) {
			if(i%2==0) {
				count++;
			}
		}
		return count;
	}
}
