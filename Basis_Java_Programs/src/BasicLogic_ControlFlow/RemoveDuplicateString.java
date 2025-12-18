package BasicLogic_ControlFlow;
import java.util.Scanner;
public class RemoveDuplicateString {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a String: ");
		String input=sc.next();
		
		String result="";
		
		for(int i=0;i<input.length();i++) {
			char current=input.charAt(i);
			
			boolean found=false;
			
			for(int j=0;j<result.length();j++) {
				if(current==result.charAt(j)) {
					found=true;
					break;
				}
			}
			
			if(!found) {
				result =result+current;
			}
		}
		
		System.out.println("String After Removing Duplicates: "+result);

	}

}
