package com.jsp.arrayQuestions;

public class EvilNumbers {
    public static void main(String[] args) {
        int[] arr = {3, 4, 5, 7, 8, 15};

        System.out.print("Evil Numbers: ");
        for (int num : arr) {
            if (isEvil(num)) {
                System.out.print(num + " ");
            }
        }
    }

    public static boolean isEvil(int n) {
        int count = 0;
        while (n > 0) {
            if ((n % 2) == 1) {
                count++;
            }
            n = n / 2;
        }
        return count % 2 == 0;
    }
}

