package arrayProgram;

public class AccessArrayElement {
	// using while loop
	public static void main(String[] args) {
		int []a=new int[] {10,20,30};
		System.out.println("Using While loop");
		int i=0;
		while(i<a.length){
			System.out.println(a[i]);
			i++;
		}
//------------------------------------------------------
		
		System.out.println("using do while");
		AccessArrayElement2.accessElement(a);
//------------------------------------------------------
		
		System.out.println("using For loop");
		AccessArrayElement3.accessElemnt(a);
//------------------------------------------------------
		
		System.out.println("Using For Each");
		AccessArrayElement4.accessElemnt(a);
	}
}

//``````````````````````````````````````````````````````

class AccessArrayElement2{
	// do while
	public static void accessElement(int[]a) {
		int i=0;
		
		do {
			System.out.println(a[i]);
			i++;
		}while(i<a.length);
			
	}
}
//````````````````````````````````````````````````````````
class AccessArrayElement3{
	// for loop 
	public static void accessElemnt(int[]a) {
		for(int i=0;i<a.length;i++) {
			System.out.println(a[i]);
		}
	}
}
//```````````````````````````````````````````````````````
class AccessArrayElement4{
	// for each
	public static void accessElemnt(int[]a) {
		for(int arr : a)
			System.out.println(arr);
	}
}