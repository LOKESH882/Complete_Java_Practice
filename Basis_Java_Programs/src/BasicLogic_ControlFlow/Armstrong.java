package BasicLogic_ControlFlow;

import java.util.Scanner;

public class Armstrong {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter The Number:");
		int num=sc.nextInt();
		int orig=num;
		int sum=0;
		int digit=0;
		int arm=0;
		int temp=num;
		while(temp!=0) {
			temp=temp/10;
			digit++;
		}
System.out.println(digit);

int rev=0;

while(num>0)
{
	int rem=num%10;
	rev=rev*10+rem;
	num=num/10;
}


if(orig==sum) {
	System.out.println("ArmStrong");
}else
	System.out.println("not");
	}

}
