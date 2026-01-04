package com.jsp.arrayQuestions;

public class ThirdMaxElement {

	public static void main(String[] args) {
		int a[]= {10,20,33,11,35,23,34,23};
		System.out.println(thirdMaxElement(a));
	}
	public static int thirdMaxElement(int a[]){
//		int max = a[0];
		int max= Integer.MIN_VALUE;
		int max1 = Integer.MIN_VALUE;
		int max2 = Integer.MIN_VALUE;
		for(int i=0;i<a.length;i++) {
			if(a[i]>max) {
				max1=max;
				max=a[i];
			}else if(a[i]>max1) {
				max2=max1;
				max1=a[i];
			}else if(a[i]>max2) {
				max2=a[i];
			}
			
		}
		return max2;
	}

}
