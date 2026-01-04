package com.jsp.arrayQuestions;

public class ProductElementDoWhile {
	public static void main(String[] args) {
		int arr [] = {10,20,30,40,50};
		System.out.println("Length: "+prodOfArray(arr));
	}
	
	public static int prodOfArray(int[]arr) {
		int prod = 1,i=0;
		do {
			prod*=arr[i];
			i++;
		}
		while(i<arr.length) ;
		return prod;
	}
}
