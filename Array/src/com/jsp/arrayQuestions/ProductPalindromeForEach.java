package com.jsp.arrayQuestions;

public class ProductPalindromeForEach {

    // method to check palindrome using while loop
    public static boolean isPalindrome(int n) {
        int temp = n;
        int res = 0;

        while (n != 0) {
            int r = n % 10;
            res = res * 10 + r;
            n = n / 10;
        }

        return res == temp;
    }

    public static void main(String[] args) {

        int[] arr = {121, 345, 111, 456, 22, 98};
        long product = 1;
        
        // forEach loop
        for (int num : arr) {
            if (isPalindrome(num)) {
                product *= num;
                
            }
        }

        System.out.println("Product Of Palindrome is:"+product);
    }
}
