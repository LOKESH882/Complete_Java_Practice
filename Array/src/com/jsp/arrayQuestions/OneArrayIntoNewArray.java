package com.jsp.arrayQuestions;

import java.util.Arrays;

public class OneArrayIntoNewArray {
	public static void main(String[] args) {
		int[]a= {1,2,3,4,5};
		System.out.println(Arrays.toString(newArray(a)));
	}
	
	public static int[] newArray(int[]a) {
		int count=0;
		for(int ele:a) {
			count++;
		}
		int []newArray=new int[count];
		
		int index=0;
		for(int ele:a) {
			newArray[index]=ele;
			index++;
		}
		return newArray;
	}
	
	

}