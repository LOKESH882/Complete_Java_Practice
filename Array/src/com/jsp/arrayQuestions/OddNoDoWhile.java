package com.jsp.arrayQuestions;

public class OddNoDoWhile {
	public static void main(String[] args) {
		int arr [] = {11,22,33,44,55};
		System.out.println("Odd No: ");
		OddNo(arr);
	}
	public static void OddNo(int[]arr) {
		int i=0;
		do {
			if(arr[i]%2!=0) {
				System.out.println(arr[i]);
			}
			i++;
		}
		while(i<arr.length) ;
	}
}
