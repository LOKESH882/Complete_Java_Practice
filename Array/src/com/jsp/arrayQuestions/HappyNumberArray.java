package com.jsp.arrayQuestions;

public class HappyNumberArray {

    public static int sumSquare(int n) {
        int sum = 0;
        while (n != 0) {
            int r = n % 10;
            sum += r * r;
            n /= 10;
        }
        return sum;
    }

    public static boolean isHappy(int n) {
        while (n != 1 && n != 4) {
            n = sumSquare(n);
        }
        return n == 1;
    }

    public static void main(String[] args) {
        int[] arr = {1, 7, 10, 12, 19};

        for (int num : arr) {
            if (isHappy(num)) {
                System.out.println(num);
            }
        }
    }
}
