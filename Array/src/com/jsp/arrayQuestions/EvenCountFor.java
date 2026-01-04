package com.jsp.arrayQuestions;

public class EvenCountFor {

	public static void main(String[] args) {
		int arr [] = {11,22,33,44,55};
		System.out.println("Even Count: "+evenCount(arr));
	}
	public static int evenCount(int []arr) {
		int count=0;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]%2==0) {
				count++;
			}
		}
		return count;
	}
}
