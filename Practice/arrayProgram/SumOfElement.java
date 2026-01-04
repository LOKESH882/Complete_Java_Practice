package arrayProgram;

public class SumOfElement {

	public static void main(String[] args) {
		int []a=new int [] {10,20,30};
// for loop
		System.out.println("Using For Loop");
		System.out.println("sum:"+sumOf(a));
//------------------------------------------------
// while loop
		System.out.println("Using While loop");
		System.out.println("sum:"+SumOfElement2.sumOf(a));
//------------------------------------------------
// while loop
		System.out.println("Using Do While loop");
		System.out.println("sum:"+SumOfElement3.sumOf(a));
//------------------------------------------------
// while loop
		System.out.println("Using forEach loop");
		System.out.println("sum:"+SumOfElement4.sumOf(a));
	}
	
//for loop
	public static int sumOf(int[]a) {
		int sum=0;
		for(int i=0;i<a.length;i++) {
			sum=sum+a[i];
		}
		return sum;
	}

}
//``````````````````````````````````````````````
// using while
class SumOfElement2{
	public static int sumOf(int[]a) {
		int sum=0;
		int i=0;
		while(i<a.length) {
			sum+=a[i];
			i++;
		}
		return sum;
	}
}
//```````````````````````````````````````````````
// Using Do while
class SumOfElement3{
	public static int sumOf(int[]a) {
		int sum=0;
		int i=0;
		do {
			sum+=a[i];
			i++;
		}while(i<a.length);
		return sum;
	}
}
//````````````````````````````````````````````````
// Using ForEach
class SumOfElement4{
	public static int sumOf(int[]a) {
		int sum=0;
		for(int arr : a)
			sum+=arr;
		return sum;
	}
}
