package com.jsp.arrayQuestions;

import java.util.Arrays;

public class PrimeEleIntoNewArray {

	public static void main(String[] args) {
		
		int []a= {1,3,2,5,6,7,8,9};
		System.out.println(Arrays.toString(primeEleIntoNewArray(a)));
	}
	
	public static int[] primeEleIntoNewArray(int[]a){
		int cnt=0;
		
		for(int i=0;i<a.length;i++) {
			if(isPrime(a[i])) {
				cnt++;
			}
		}
		int[]res=new int[cnt];
		int index=0;
		for(int i=0;i<a.length;i++) {
			if(isPrime(a[i])) {
				res[index]=a[i];
				index++;
			}
		}
		return res;
	}
	
	public static boolean isPrime(int a) {
		int count=0;
		int[] primeEle=new int[count];
		for(int i=1;i<=a;i++) {
			if(a%i==0) {
				count++;
			}
			
		}
		return count ==2;
		
	}
	
}