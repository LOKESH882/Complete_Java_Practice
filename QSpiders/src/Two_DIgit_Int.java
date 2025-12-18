import java.util.Scanner;

public class Two_DIgit_Int {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter The Number: ");
		int n = sc.nextInt();
		if(n>=10 && n<=99) {
			System.out.println(n+" Is Two Digit Number.");
		}
		else
			System.out.println("Number Is Not Two Digit.");

	}

}
