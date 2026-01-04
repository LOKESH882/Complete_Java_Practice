package com.jsp.arrayQuestions;

public class FirstMinElement {

	public static void main(String[] args) {
		int a[]= {10,20,33,11,35,23,34,34,23};
		System.out.println(firstMinElement(a));
	}
	
	public static int firstMinElement(int a[]){
//		int min = a[0];
		int min = Integer.MAX_VALUE;
		for(int i=0;i<a.length;i++) {
			if(a[i]<min) {
				min=a[i];
			}
		}
		return min;
	}

}
