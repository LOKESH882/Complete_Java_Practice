package arrayProgram;

public class OddCount {

	public static void main(String[] args) {
		int []a=new int[] {1,2,3,4,5,6,7};
// for loop
		System.out.println("Using For Loop");
		System.out.println(oddCount(a));
//------------------------------------------------
// while loop
		System.out.println("Using While loop");
		System.out.println(OddCount2.oddCount(a));
//------------------------------------------------
// while loop
		System.out.println("Using Do While loop");
		System.out.println(OddCount3.oddCount(a));
//------------------------------------------------
// while loop
		System.out.println("Using forEach loop");
		System.out.println(OddCount4.oddCount(a));		

	}
	
//For Loop
	public static int oddCount(int[]a) {
		int count=0;
		for(int i=0;i<a.length;i++) {
			if(a[i]%2!=0) {
				count++;
			}
		}
		return count;
	}
}
//```````````````````````````````````````````````````````````
//While loop
class OddCount2{
	public static int oddCount(int[]a) {
		int i=0;
		int count=0;
		while(i<a.length) {
			if(a[i]%2!=0) {
				
				count++;
			}
			i++;
		}
		return count;
	}
}
//```````````````````````````````````````````````````````````
//Do While
class OddCount3{
	public static int oddCount(int[]a) {
		int i=0, count=0;
		do {
			if(a[i]%2!=0) {
				
				count++;
			}
			i++;    
		}while(i<a.length);
		return count;
	}
}
//``````````````````````````````````````````````````````````
//ForEach
class OddCount4{
	public static int oddCount(int[]a) {
		int count=0;
		for(int arr : a) {
			if(arr%2!=0) {
				
				count++;
			}
		}
		return count;	
	}
}