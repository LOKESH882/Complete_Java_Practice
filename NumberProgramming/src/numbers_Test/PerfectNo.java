package numbers_Test;
import java.util.Scanner;
public class PerfectNo {
	public static void main(String[] args) {
		System.out.println("Enter A number: ");
		Scanner sc = new Scanner(System.in);
		int n= sc.nextInt();
		int sum=0;
		for(int i=1;i<=n/2;i++) {
			if(n%i==0) {
				sum=sum+i;
			}
		}
		if(n==sum) {
			System.out.println("perfect NO");
		}
		else
			System.out.println("not A perfect");
		sc.close();
	}
}