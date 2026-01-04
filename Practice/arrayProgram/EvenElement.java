package arrayProgram;

public class EvenElement {

	public static void main(String[] args) {
		int []a=new int[] {1,2,3,4};
// for loop
		System.out.println("Using For Loop");
		evenElement(a);
//------------------------------------------------
// while loop
		System.out.println("Using While loop");
		EvenElement2.evenElement(a);
//------------------------------------------------
// while loop
		System.out.println("Using Do While loop");
		EvenElement3.evenElement(a);
//------------------------------------------------
// while loop
		System.out.println("Using forEach loop");
		EvenElement4.evenElement(a);		

	}
	
//For Loop
	public static void evenElement(int[]a) {
		for(int i=0;i<a.length;i++) {
			if(a[i]%2==0) {
				System.out.println(a[i]);
			}
		}
	}
}
//```````````````````````````````````````````````````````````
//While loop
class EvenElement2{
	public static void evenElement(int[]a) {
		int i=0;
		while(i<a.length) {
			if(a[i]%2==0) {
				System.out.println(a[i]);
			}
			i++;
		}
	}
}
//```````````````````````````````````````````````````````````
//Do While
class EvenElement3{
	public static void evenElement(int[]a) {
		int i=0;
		do {
			if(a[i]%2==0) {
				System.out.println(a[i]);
			}
			i++;    
		}while(i<a.length);
	}
}
//``````````````````````````````````````````````````````````
//ForEach
class EvenElement4{
	public static void evenElement(int[]a) {
		for(int arr : a) {
			if(arr%2==0) {
				System.out.println(arr);
			}
		}
			
	}
}