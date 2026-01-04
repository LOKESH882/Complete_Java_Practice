package com.jsp.arrayQuestions;

import java.util.Arrays;

public class EvenEleIntoNewArray {

	
	
	public static void main(String[] args) {
		int[]a= {1,2,3,4,5};
		System.out.println(Arrays.toString(onlyEvenEle(a)));
	}
	
	public static int[] onlyEvenEle(int[]a) {
		int count=0;
		for(int i=0;i<=a.length-1;i++) {
			if(a[i]%2==0)
				count++;
		}
		
		int[]evenEle=new int[count];
		int index=0;
		for(int i=0;i<a.length;i++) {
			if(a[i]%2==0) {
				evenEle[index]=a[i];
				index++;
			}
		}
		return evenEle;
	}
}
