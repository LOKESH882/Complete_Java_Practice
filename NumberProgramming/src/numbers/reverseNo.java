package numbers;

import java.util.Scanner;

public class reverseNo {

	public static void main(String[] args) {
		System.out.println("Enter Number:-");
		Scanner sc = new Scanner(System.in);
		int num = sc.nextInt();
		int res=0;
		while(num!=0) {
			int t = num%10;
			res=res*10+t;
			num=num/10;
		}
System.out.println(res);
	}

}
