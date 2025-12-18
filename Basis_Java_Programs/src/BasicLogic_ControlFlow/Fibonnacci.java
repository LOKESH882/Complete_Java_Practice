package BasicLogic_ControlFlow;

import java.util.Scanner;

public class Fibonnacci {

	public static void main(String[] args) {
		System.out.println("Enter How Many Numbers You Want::  ");
		Scanner sc= new Scanner(System.in);
		int num=sc.nextInt();
		int a=0;
		int b=1;
		int c;
		int i=0;
		System.out.println(a);
		System.out.println(b);
		while(i<num) {
			c=a+b;
			System.out.println(c);
			a=b;
			b=c;
			i++;
		}

	}

}
