package arrayProgram;

public class AccessElementBackword {

	public static void main(String[] args) {
		// for loop
		int []a=new int [] {10,20,30};
		
		System.out.println("using for loop");
		for(int i=a.length-1;i>=0;i--) {
			System.out.println(a[i]);
		}
//------------------------------------------------------
// while loop
		System.out.println("Using while loop");
		AccessElementBackword2.accessElemnt(a);
//------------------------------------------------------
// do while loop
		System.out.println("Using Do while");
		AccessElementBackword3.accessElemnt(a);
	}
}
//```````````````````````````````````````````````````````
class AccessElementBackword2{
	// while loop
	public static void accessElemnt(int[]a) {
		int i=a.length-1;
		while(i>=0){
			System.out.println(a[i]);
			i--;
		}
	}
}
//```````````````````````````````````````````````````````
class AccessElementBackword3{
	// do while
	public static void accessElemnt(int[]a) {
		int i=a.length-1;
		do {
			System.out.println(a[i]);
			i--;
		}while(i>=0);
	}
}