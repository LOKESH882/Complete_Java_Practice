package com.jsp.arrayQuestions;

public class OddCountWhile {
	public static void main(String[] args) {
		int arr [] = {11,22,33,44,55};
		System.out.println("Odd Count: "+oddCount(arr));
	}
	public static int oddCount(int []arr) {
		int count=0,i=0;
		while(i<arr.length){
			if(arr[i]%2!=0) {
				count++;
			}
			i++;
		}
		return count;
	}
}
