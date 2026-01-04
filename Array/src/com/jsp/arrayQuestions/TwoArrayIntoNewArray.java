package com.jsp.arrayQuestions;

import java.util.Arrays;

public class TwoArrayIntoNewArray {
	public static void main(String[] args) {
		int[]a= {1,2,3,4,5};
		int []b= {6,7,8,9};
		System.out.println(Arrays.toString(newArray(a,b)));
	}
	
	public static int[] newArray(int[]a,int[]b) {
		
		int []newArray=new int[a.length+b.length];
		
		int index=0;
		for(int ele:a) {
			newArray[index]=ele;
			index++;
		}
		for(int ele:b) {
			newArray[index]=ele;
			index++;
		}
		return newArray;
	}
	public static int[] mergeTwoArrEle(int[]a,int[]b) {
		
		int res[]=new int[a.length+b.length];
		return res;
	}
	

}