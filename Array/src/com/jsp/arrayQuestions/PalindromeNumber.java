package com.jsp.arrayQuestions;

public class PalindromeNumber {

	public static void main(String[] args) {
		int[]a={10,20,11,22,111};
		System.out.println("palindrome Element:");
		for (int i = 0; i < a.length; i++) {
            if (isPalindrome(a[i])) {
                System.out.println(a[i]);
            }
        }
	}
	
	public static boolean isPalindrome(int n) {
		int temp=n;
		int res=0;
		while(n!=0) {
			int r=n%10;
			res=res*10+r;
			n=n/10;
		}
		if (res == temp)
            return true;
        else
            return false;
	}
}
