package com.jsp.arrayQuestions;

public class SecondMaxElement {

	public static void main(String[] args) {
		int a[]= {10,20,33,11,35,23,34,34,23};
		System.out.println(secondMaxElement(a));
	}
	public static int secondMaxElement(int a[]){
//		int max = a[0];
		int max= Integer.MIN_VALUE;
		int max1 = Integer.MIN_VALUE;
		for(int i=0;i<a.length;i++) {
			if(a[i]>max) {
				max1=max;
				max=a[i];
			}else if(a[i]>max1 && a[i]<max)
				max1=a[i];
		}
		return max1;
	}

}
