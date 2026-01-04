package com.jsp.arrayQuestions;

public class SecondMinElement {

	public static void main(String[] args) {
		int a[]= {10,20,33,11,35,23,34,34,23};
		System.out.println(secondMinElement(a));

	}
	
	public static int secondMinElement(int a[]) {
		int min= Integer.MAX_VALUE;
		int min1 = Integer.MAX_VALUE;
		for(int i=0;i<a.length;i++) {
			if(a[i]<min) {
				min1=min;
				min=a[i];
			}else if(a[i]>min1 && a[i]<min)
				min1=a[i];
		}
		return min1;
	}
}
