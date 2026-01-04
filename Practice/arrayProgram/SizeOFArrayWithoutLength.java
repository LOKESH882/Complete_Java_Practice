package arrayProgram;

public class SizeOFArrayWithoutLength {

	public static void main(String[] args) {
		int[]a=new int[] {10,20,30};
		
// forEach
		System.out.println("Using ForEach");
		System.out.println("lenth:"+sizeOfArray(a));
//---------------------------------------------------------
// using try catch
		System.out.println("Using Try Catch");
		System.out.println("length:"+sizeOfArray(a));
	}
	
	//foreach
	public static int sizeOfArray(int[]a) {
		int count=0;
		for(int arr : a)
			count++;
		return count;
	}
}
//```````````````````````````````````````````````````````
class SizeOFArrayWithoutLength2{
	// try catch
	public static int sizeOfArray(int []a) {
		int count=0;
		try {
			while(true) {
			    int temp=a[count];
				count++;
			}
		}catch(Exception e) {
			
		}
		return count;
	}
}
