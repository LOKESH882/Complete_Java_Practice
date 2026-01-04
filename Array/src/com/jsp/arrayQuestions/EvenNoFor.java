package com.jsp.arrayQuestions;

public class EvenNoFor {

	public static void main(String[] args) {
		int arr [] = {11,22,33,44,55};
		System.out.println("Even No: ");
		EvenNo(arr);
	}
	public static void EvenNo(int[]arr) {
		for(int i=0;i<arr.length;i++) {
			if(arr[i]%2==0) {
				System.out.println(arr[i]);
			}
		}
	}

}
