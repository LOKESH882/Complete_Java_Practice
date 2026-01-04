package com.jsp.arrayQuestions;

public class BackwardDoWhile {

	public static void main(String[] args) {
		int arr [] = {10,20,30,40,50};
		int i=arr.length-1;
		do {
			System.out.println(arr[i]);
			i--;
		}
		while(i>=0);

	}

}
