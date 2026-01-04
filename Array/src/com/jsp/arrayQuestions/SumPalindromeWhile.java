package com.jsp.arrayQuestions;

public class SumPalindromeWhile {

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
        int sum = 0;
        int i = 0;

        
        while (i < arr.length) {
            if (isPalindrome(arr[i])) {
                sum = sum + arr[i];
            }
            i++;
        }

        System.out.println("Sum of palindrome elements = " + sum);
    }
}
