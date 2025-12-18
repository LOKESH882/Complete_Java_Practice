package numbers_Test;
import java.util.Scanner;
public class StrongNo {
	public static void main(String[] args) {
		System.out.println("Enter A number: ");
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		if(StrongNo(n)) {
			System.out.println("Strong No...");
		}else {
			System.out.println("Not A Strong No...");
		}
	}
	public static int fact(int f) {
		int fact=1;
		for(int i=1;i<=f;i++) {
			fact=fact*i;
		}
		return fact;
	}
	
	public static boolean StrongNo(int n) {
		int sum=0;
		int temp=n;
		while(n!=0) {
			int r=n%10;
			sum=sum+(fact(r));
			n=n/10;
		}
		return temp==sum;
	}

}
