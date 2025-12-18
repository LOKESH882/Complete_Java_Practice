package numbers;
import java.util.Scanner;
public class ArmStrongAnyDigit {
	public static void main(String[] args) {
		System.out.println("Enter A Number:");
		Scanner sc =  new Scanner(System.in);
		int n= sc.nextInt();
		System.out.println(armstrong(n));
	}
	public static int Digit(int n) {
		int count=0;
		int temp=n;
		while(temp!=0) {
			temp=temp/10;
			count++;
		}
		return count;
	}
	public static String armstrong(int n) {
		int num=n;
		int Digit=Digit(n);
		int sum=0;
		while(n!=0) {
			int r=n%10;
			int res=1;
		for(int i=1;i<=Digit;i++) {
			res=res*r;
		}
		sum=sum+res;
		n=n/10;
		}
		if (sum==num) {
			return "ArmStrong Number";
		}
		return "Not A Armstrong Number";
	}
}
