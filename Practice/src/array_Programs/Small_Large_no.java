package array_Programs;

import java.util.Scanner;

public class Small_Large_no {

	public static void main(String[] args) {
		System.out.println("Enter the no of Elements: ");
		Scanner sc = new Scanner(System.in);
		int n= sc.nextInt();
		
		int [] arr=new int[n];
		
		System.out.println("Enter The Elements: ");
		for(int i=0;i<n;i++) {
			arr[i]=sc.nextInt();
		}
		for(int i=0;i<n;i++) {
			for(int j=i+1;j<n;j++) {
				if(arr[i]<arr[j]) {
					int temp=arr[i];
					arr[i]=arr[j];
					arr[j]=temp;
				}
			}
		}
		System.out.println("Smallest No: "+arr[0]);
		System.out.println("largest No: "+arr[n-1]);
		

	}

}
