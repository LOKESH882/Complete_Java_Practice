package numbers_Test;

import java.util.Scanner;

public class ArmstrongNo {

	public static void main(String[] args) {
		System.out.println("enter the number: ");
		Scanner sc = new Scanner(System.in);
		int n=sc.nextInt();
	if(isArmStrong(n)) {
		System.out.println("ArmStrong Number...");
	}else
	System.out.println("Not A ArmStrong Number...");
		
	}
	
	public static int count(int n) {
		int temp=n;
		int count=0;
		while(temp!=0) {
			count++;
			temp=temp/10;
		}
		return count;
	}
	
	public static int power(int b,int p) {
		int sum=1;
		for(int i=1;i<=p;i++) {
			sum=sum*b;
		}
		return sum;
	}
	public static boolean isArmStrong(int n) {
		int c=count(n);
		int temp=n;
		int sum=0;
		while(n!=0) {
			int r=n%10;
			sum=sum+power(r,c);
			n=n/10;
		}
		return sum==temp;
	}
}
