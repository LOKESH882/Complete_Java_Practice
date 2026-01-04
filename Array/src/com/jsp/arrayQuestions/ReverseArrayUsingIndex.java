package com.jsp.arrayQuestions;

import java.util.Arrays;

public class ReverseArrayUsingIndex {
	
	public static void main(String[] args) {
		int []a={10,20,30,40,50};
		System.out.println(Arrays.toString(revEle(a)));
		System.out.println("without temp");
		System.out.println(Arrays.toString(reverse(a)));
		System.out.println("Using new array");
		System.out.println(Arrays.toString(reverse2(a)));
	}
	
	public static int[] revEle(int[]a) {
		int start=0;
		int end=a.length-1;
		
		while(start<=end) {
			int temp=a[start];
			a[start]=a[end];
			a[end]=temp;
			start++;
			end--;
			
		}
		return a;
	}
	
	// without swap or without temp
	
	public static  int[] reverse(int []a) {
		int start=0;
		int end=a.length-1;
		
		while(start<end) {
			
			a[start]=a[start]+a[end];
			a[end]=a[start]-a[end];
			a[start]=a[start]-a[end];
			start++;
			end--;
			
		}
		return a;
	}
	
	// using new array
	public static  int[] reverse2(int []a) {
		int []res=new int[a.length];
		int index=0;
		for(int i=a.length-1;i>=0;i--) {
			res[index]=a[i];
			index++;
		}
		return res;
		
	}
}