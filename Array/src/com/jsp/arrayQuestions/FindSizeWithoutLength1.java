package com.jsp.arrayQuestions;

public class FindSizeWithoutLength1 {

	public static void main(String[] args) {
		int arr [] = {10,20,30,40,50};
		System.out.println("Length: "+lengthOfArray(arr));
	}
	public static int lengthOfArray(int[]arr) {
		int count = 0;
		try {
			while(true) {
				int temp = arr[count];
				count++;
			}
			}catch (ArrayIndexOutOfBoundsException e) {	
			}
			return count;
		}
}
