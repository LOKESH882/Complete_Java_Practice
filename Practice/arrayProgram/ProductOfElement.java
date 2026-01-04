package arrayProgram;

public class ProductOfElement {

	public static void main(String[] args) {
		int[]a=new int [] {10,20,30};
//for loop		
		System.out.println("Using For Loop");
		System.out.println("product:"+productOf(a));
//--------------------------------------------------------
//while loop
		System.out.println("Using while loop");
		System.out.println("product:"+ProductOfElement2.productOf(a));
//--------------------------------------------------------
//while loop
		System.out.println("Using Do while loop");
		System.out.println("product:"+ProductOfElement3.productOf(a));
//--------------------------------------------------------
//while loop
		System.out.println("Using ForEach loop");
		System.out.println("product:"+ProductOfElement4.productOf(a));		
		
	}
// for loop
	public static int productOf(int[]a) {
		int product=1;
		for(int i=0;i<a.length;i++) {
			product*=a[i];
		}
		return product;
	}
}
//```````````````````````````````````````````````````````````
// while loop
class ProductOfElement2{
	public static int productOf(int[]a) {
		int i=0, product=1;
		while(i<a.length) {
			product*=a[i];
			i++;
		}
		return product;
	}
}
//```````````````````````````````````````````````````````````
// do while
class ProductOfElement3{
	public static int productOf(int[]a) {
		int i=0, product=1;
		do {
			product*=a[i];
			i++;
		}while(i<a.length);
		return product;
	}
}
//````````````````````````````````````````````````````````````````````````
// ForEach
class ProductOfElement4{
	public static int productOf(int[]a) {
		int product=1;
		for(int arr : a )
			product*=arr;
		return product;
	}
}
