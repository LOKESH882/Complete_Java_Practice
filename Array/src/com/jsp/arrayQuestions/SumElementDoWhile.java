package com.jsp.arrayQuestions;

public class SumElementDoWhile {

	public static void main(String[] args) {
		int arr [] = {10,20,30,40,50};
		System.out.println("Length: "+sumOfArray(arr));
	}
	
	public static int sumOfArray(int[]arr) {
		int sum = 0,i=0;
		do {
			sum+=arr[i];
			i++;
		}
		while(i<arr.length) ;
		return sum;
	}
}
