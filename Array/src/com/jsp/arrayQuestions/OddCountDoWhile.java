package com.jsp.arrayQuestions;

public class OddCountDoWhile {
	public static void main(String[] args) {
		int arr [] = {11,22,33,44,55};
		System.out.println("Odd Count: "+oddCount(arr));
	}
	public static int oddCount(int []arr) {
		int count=0,i=0;
		do {
			{
				if(arr[i]%2!=0) {
					count++;
				}
				i++;
			}
		}
		while(i<arr.length);
		return count;
	}
}
