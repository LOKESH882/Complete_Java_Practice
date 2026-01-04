package com.basic.ArrayPrograms;

import java.util.Scanner;

public class LoopForwardBackward {

	public static void main(String[] args) {
		int []a=new int[3];
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter The "+a.length+" no:");
		for(int i=0;i<a.length;i++) {
			a[i]=sc.nextInt();
		}
		System.out.println("=== Forward ===");
		for(int i=0;i<a.length;i++) {
			System.out.println(a[i]);
		}
		System.out.println("=== Backward ===");
		for(int i=a.length-1;i>=0;i--) {
			System.out.println(a[i]);
		}

	}

}
