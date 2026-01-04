package com.jsp.arrayQuestions;

public class ProductElementFor {
	public static void main(String[] args) {
		int arr [] = {10,20,30,40,50};
		System.out.println("Length: "+productOfArray(arr));
	}
	
	public static int productOfArray(int[]arr) {
		int prod = 1;
		for(int i=0;i<arr.length;i++) {
			prod*=arr[i];
		}
		return prod;
	}
}
