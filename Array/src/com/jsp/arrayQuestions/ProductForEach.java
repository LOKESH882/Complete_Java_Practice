package com.jsp.arrayQuestions;

public class ProductForEach {
	public static void main(String[] args) {
		int arr [] = {10,20,30,40,50};
		System.out.println("Length: "+productOfArray(arr));
	}
	
	public static int productOfArray(int[]arr) {
		int prod = 1;
		for(int i:arr) {
			prod*=i;
		}
		return prod;
	}
}
