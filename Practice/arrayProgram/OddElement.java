package arrayProgram;

public class OddElement {

	public static void main(String[] args) {
		int []a=new int[] {1,2,3,4};
// for loop
		System.out.println("Using For Loop");
		oddElement(a);
//------------------------------------------------
// while loop
		System.out.println("Using While loop");
		OddElement2.oddElement(a);
//------------------------------------------------
// while loop
		System.out.println("Using Do While loop");
		OddElement3.oddElement(a);
//------------------------------------------------
// while loop
		System.out.println("Using forEach loop");
		OddElement4.oddElement(a);		

	}
	
//For Loop
	public static void oddElement(int[]a) {
		for(int i=0;i<a.length;i++) {
			if(a[i]%2!=0) {
				System.out.println("oddElement:"+a[i]);
			}
		}
	}
}
//```````````````````````````````````````````````````````````
//While loop
class OddElement2{
	public static void oddElement(int[]a) {
		int i=0;
		while(i<a.length) {
			if(a[i]%2!=0) {
				System.out.println(a[i]);
			}
			i++;
		}
	}
}
//```````````````````````````````````````````````````````````
//Do While
class OddElement3{
	public static void oddElement(int[]a) {
		int i=0;
		do {
			if(a[i]%2!=0) {
				System.out.println(a[i]);
			}
			i++;    
		}while(i<a.length);
	}
}
//``````````````````````````````````````````````````````````
//ForEach
class OddElement4{
	public static void oddElement(int[]a) {
		for(int arr : a) {
			if(arr%2!=0) {
				System.out.println(arr);
			}
		}
			
	}
}