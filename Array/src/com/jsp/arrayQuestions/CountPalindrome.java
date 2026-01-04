package com.jsp.arrayQuestions;

public class CountPalindrome {

    // method to check palindrome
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
        int count = 0;

        // loop to count palindrome elements
        for (int num : arr) {
            if (isPalindrome(num)) {
                count++;
            }
        }

        System.out.println("Count of palindrome elements = " + count);
    }
}
