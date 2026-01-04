package com.jsp.arrayQuestions;

public class OddNoForEach {
	public static void main(String[] args) {
		int arr [] = {11,22,33,44,55};
		System.out.println("Odd No: ");
		OddNo(arr);
	}
	public static void OddNo(int[]arr) {
		for(int i:arr) {
			if(i%2!=0) {
				System.out.println(i);
			}
		}
	}
}
