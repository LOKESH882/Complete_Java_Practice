package com.jsp.arrayQuestions;

public class SumElementWhile {

	public static void main(String[] args) {
		int arr [] = {10,20,30,40,50};
		System.out.println("Length: "+sumOfArray(arr));
	}
	
	public static int sumOfArray(int[]arr) {
		int sum = 0,i=0;
		while(i<arr.length) {
			sum+=arr[i];
		}
		return sum;
	}
}
