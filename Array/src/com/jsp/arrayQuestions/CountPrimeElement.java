package com.jsp.arrayQuestions;

public class CountPrimeElement {

	public static void main(String[] args) {
		
		int []a= {1,3,2,5,6,7,8,9};
		int count=0;
		for(int i = 0; i < a.length; i++) {
			if (isPrime(a[i])) {
                count++;
            }
		}
		System.out.println("count-- of prime elements = " + count);
	}
		
	public static boolean isPrime(int a) {
		int count=0;
		for(int i=1;i<=a;i++) {
			if(a%i==0) {
				count++;
			}
			
		}
		return count ==2;
	}
}
