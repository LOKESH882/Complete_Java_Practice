package com.jsp.arrayQuestions;

public class AverageArray {

	public static void main(String[] args) {
		int[]a= {10,20,30,40};
		System.out.println(average(a));

	}
	public static int average(int[]a) {
		int sum=0;
		for(int arr : a) {
			sum+=arr;
			
		}
		return sum/a.length;
	}

}