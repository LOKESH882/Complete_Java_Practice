package com.jsp.arrayQuestions;

public class FirstMaxElement {
// WAP to Print First Max Ele in array
	public static void main(String[] args) {
		int a[]= {10,20,33,11,35,23,34,34,23};
		System.out.println(firstMaxElement(a));

	}
	public static int firstMaxElement(int a[]){
//		int max = a[0];
		int max= Integer.MIN_VALUE;
		for(int i=0;i<a.length;i++) {
			if(a[i]>max) {
				max=a[i];
			}
		}
		return max;
	}

}
