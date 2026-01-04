package com.jsp.arrayQuestions;

public class NthMinEle {

	public static void main(String[] args) {
		int [] a= {1,2,3,4,5};
		System.out.println((nthMinEle(a,2)));

	}
	public static int nthMinEle(int[] a,int n) {
		int min = Integer.MAX_VALUE;
		for(int k=1;k<=n;k++) {
			min=Integer.MAX_VALUE;
			for(int i=0;i<a.length;i++) {
				if(a[i]<min)
					min=a[i];
			}
		
		for(int i=0;i<a.length;i++) {
			if(a[i] == min) {
				a[i] = Integer.MAX_VALUE;
			}
		}
	}
		return min;
	}

}
