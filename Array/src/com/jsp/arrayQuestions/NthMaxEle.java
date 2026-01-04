package com.jsp.arrayQuestions;
public class NthMaxEle {
	public static void main(String[] args) {
		int [] a= {1,2,3,4,5};
		System.out.println((nthMaxEle(a,2)));
	}
	
	public static int nthMaxEle(int[] a,int n) {
		int max = Integer.MIN_VALUE;
		for(int k=1;k<=n;k++) {
			max=Integer.MIN_VALUE;
			for(int i=0;i<a.length;i++) {
				if(a[i]>max)
					max=a[i];
			}
		
		for(int i=0;i<a.length;i++) {
			if(a[i] == max) {
				a[i] = Integer.MIN_VALUE;
			}
		}
	}
		return max;
	}

}
