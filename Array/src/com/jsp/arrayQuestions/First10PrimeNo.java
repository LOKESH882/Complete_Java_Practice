package com.jsp.arrayQuestions;

import java.util.Arrays;
import java.util.Scanner;

public class First10PrimeNo {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("from Where You Want 10 Prime No: ");
		int num = sc.nextInt();
		System.out.println(Arrays.toString(first10Prime(num)));
	}
	
	public static int[] first10Prime(int num){
		int[]res = new int[10];
		int count=0;
		while(count<10) {
			if(isPrime(num)) {
				res[count++]=num;
			}
			num++;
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
		return count == 2;
	}
}
