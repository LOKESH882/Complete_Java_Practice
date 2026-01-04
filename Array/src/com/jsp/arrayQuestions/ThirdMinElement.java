package com.jsp.arrayQuestions;

public class ThirdMinElement {

	public static void main(String[] args) {
		int a[]= {10,20,33,11,35,23,34,23};
		System.out.println(thirdMinElement(a));

	}
	public static int thirdMinElement(int a[]){
//		int max = a[0];
		int min= Integer.MAX_VALUE;
		int min1 = Integer.MAX_VALUE;
		int min2 = Integer.MAX_VALUE;
		for(int i=0;i<a.length;i++) {
			if(a[i]<min) {
				min1=min;
				min=a[i];
			}else if(a[i]<min1) {
				min2=min1;
				min1=a[i];
			}else if(a[i]<min2) {
				min2=a[i];
			}
			
		}
		return min2;
	}

}
