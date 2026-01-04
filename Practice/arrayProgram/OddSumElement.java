package arrayProgram;

public class OddSumElement {

	public static void main(String[] args) {
		int []a= {1,2,3,4,5};
		System.out.println("sum:"+oddElement(a));
		//---------------------------------------
		System.out.println(OddSumElement2.oddElement(a));
		//-------------------------------------------
		System.out.println(OddSumElement3.oddElement(a));
		//---------------------------------------------
		System.out.println(OddSumElement4.oddElement(a));
		
		
	}
	
		public static int oddElement(int[]a) {
			int sum=0;
			for(int i=0;i<a.length;i++) {
				if(a[i]%2!=0) {
					sum+=a[i];
					
				}
			}
			return sum;
		}
	}
//````````````````````````````````````
class OddSumElement2{
	public static int oddElement(int[]a) {
		int i=0 ,sum=0;
		while(i<a.length) {
			if(a[i]%2!=0) {
				sum+=a[i];
			}
			i++;
		}
		return sum;
	}
}
//`````````````````````````````````````````````
class OddSumElement3{
	public static int oddElement(int[]a) {
		int i=0,sum=0;
		do {
			if(a[i]%2!=0) {
				sum+=a[i];
			}
			i++;    
		}while(i<a.length);
		return sum;
	}
}
//``````````````````````````````````````````````
class OddSumElement4{
	public static int oddElement(int[]a) {
		int sum=0;
		for(int arr : a) {
			if(arr%2!=0) {
				sum+=arr;
			}
		}
		return sum;
			
	}
}
	


