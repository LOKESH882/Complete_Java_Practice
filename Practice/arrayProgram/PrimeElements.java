package arrayProgram;

public class PrimeElements {

	public static void main(String[] args) {
		
		int []a= {1,3,2,5,6,7,8,9};
		for(int ele:a) {
			if(isPrime(ele)) {
				System.out.println("prime ele:"+ele);
				
			}
		}
		
	}
	
	public static boolean isPrime(int a) {
		int count=0;
		for(int i=1;i<=a;i++) {
			if(a%i==0) {
				count++;
			}
			
		}
		return count ==2;
	}
}
