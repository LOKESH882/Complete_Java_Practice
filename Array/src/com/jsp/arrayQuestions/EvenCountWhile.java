package com.jsp.arrayQuestions;

public class EvenCountWhile {
	public static void main(String[] args) {
		int arr [] = {11,22,33,44,55};
		System.out.println("Even Count: "+evenCount(arr));
	}
	public static int evenCount(int []arr) {
		int count=0,i=0;
		while(i<arr.length){
			if(arr[i]%2==0) {
				count++;
			}
			i++;
		}
		return count;
	}
}
