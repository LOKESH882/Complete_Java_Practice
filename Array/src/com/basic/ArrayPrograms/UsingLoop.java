package com.basic.ArrayPrograms;

import java.util.Scanner;

public class UsingLoop {

	public static void main(String[] args) {
		int []a=new int[3];
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter The "+a.length+" no:");
		for(int i=0;i<a.length;i++) {
			a[i]=sc.nextInt();
		}
		System.out.println(a[0]);
		System.out.println(a[1]);
		System.out.println(a[2]);
		
		

	}

}
