package com.jsp.arrayQuestions;

public class EvenNoWhile {

	public static void main(String[] args) {
		int arr [] = {11,22,33,44,55};
		System.out.println("Even No: ");
		EvenNo(arr);
	}
	public static void EvenNo(int[]arr) {
		int i=0;
		while(i<arr.length) {
			if(arr[i]%2==0) {
				System.out.println(arr[i]);
			}
			i++;
		}
	}

}
