package arrayProgram;

public class EvenSumElement {

	public static void main(String[] args) {
		int []a= {1,2,3,4,5};
		System.out.println("sum:"+evenElement(a));
		//---------------------------------------
		System.out.println(EvenSum2.evenElement(a));
		//-------------------------------------------
		System.out.println(EvenSum3.evenElement(a));
		//---------------------------------------------
		System.out.println(EvenSum4.evenElement(a));
		
		
	}
	
		public static int evenElement(int[]a) {
			int sum=0;
			for(int i=0;i<a.length;i++) {
				if(a[i]%2==0) {
					sum+=a[i];
					
				}
			}
			return sum;
		}
	}
//````````````````````````````````````
class EvenSum2{
	public static int evenElement(int[]a) {
		int i=0 ,sum=0;
		while(i<a.length) {
			if(a[i]%2==0) {
				sum+=a[i];
			}
			i++;
		}
		return sum;
	}
}
//`````````````````````````````````````````````
class EvenSum3{
	public static int evenElement(int[]a) {
		int i=0,sum=0;
		do {
			if(a[i]%2==0) {
				sum+=a[i];
			}
			i++;    
		}while(i<a.length);
		return sum;
	}
}
//``````````````````````````````````````````````
class EvenSum4{
	public static int evenElement(int[]a) {
		int sum=0;
		for(int arr : a) {
			if(arr%2==0) {
				sum+=arr;
			}
		}
		return sum;
			
	}
}
	


