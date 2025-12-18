package numbers;

import java.util.Scanner;

public class CountEvenOdd {

	public static void main(String[] args) {
		System.out.println("Enter Number:-");
		Scanner sc = new Scanner(System.in);
		int num=sc.nextInt();
		int even = 0;
		int odd=0;
		while(num!=0) {
			int t = num%10;
			if(t%2==0) {
				even++;
			}
			else {
				odd++;
			}
			num=num/10;
		}
		System.out.println("odd count "+odd);
		System.out.println("even count "+even);
	}

}
