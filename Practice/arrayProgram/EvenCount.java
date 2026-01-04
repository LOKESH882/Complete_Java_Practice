package arrayProgram;

public class EvenCount {

	public static void main(String[] args) {
		int []a=new int[] {1,2,3,4,5,6};
// for loop
		System.out.println("Using For Loop");
		System.out.println(evenCount(a));
//------------------------------------------------
// while loop
		System.out.println("Using While loop");
		System.out.println(EvenCount2.evenCount(a));
//------------------------------------------------
// while loop
		System.out.println("Using Do While loop");
		System.out.println(EvenCount3.evenCount(a));
//------------------------------------------------
// while loop
		System.out.println("Using forEach loop");
		System.out.println(EvenCount4.evenCount(a));		

	}
	
//For Loop
	public static int evenCount(int[]a) {
		int count=0;
		for(int i=0;i<a.length;i++) {
			if(a[i]%2==0) {
				count++;
			}
		}
		return count;
	}
}
//```````````````````````````````````````````````````````````
//While loop
class EvenCount2{
	public static int evenCount(int[]a) {
		int i=0;
		int count=0;
		while(i<a.length) {
			if(a[i]%2==0) {
				
				count++;
			}
			i++;
		}
		return count;
	}
}
//```````````````````````````````````````````````````````````
//Do While
class EvenCount3{
	public static int evenCount(int[]a) {
		int i=0, count=0;
		do {
			if(a[i]%2==0) {
				
				count++;
			}
			i++;    
		}while(i<a.length);
		return count;
	}
}
//``````````````````````````````````````````````````````````
//ForEach
class EvenCount4{
	public static int evenCount(int[]a) {
		int count=0;
		for(int arr : a) {
			if(arr%2==0) {
				
				count++;
			}
		}
		return count;	
	}
}