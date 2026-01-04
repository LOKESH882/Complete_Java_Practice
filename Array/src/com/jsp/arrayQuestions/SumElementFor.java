package com.jsp.arrayQuestions;

public class SumElementFor {

	public static void main(String[] args) {
		int arr [] = {10,20,30,40,50};
		System.out.println("Length: "+sumOfArray(arr));
	}
	
	public static int sumOfArray(int[]arr) {
		int sum = 0;
		for(int i=0;i<arr.length;i++) {
			sum+=arr[i];
		}
		return sum;
	}

}
