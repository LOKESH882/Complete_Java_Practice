package com.jsp.arrayQuestions;

public class NeonNumberArray {

    public static boolean isNeon(int n) {
        int sq = n * n;
        int sum = 0;

        while (sq != 0) {
            sum += sq % 10;
            sq /= 10;
        }
        return sum == n;
    }

    public static void main(String[] args) {
        int[] arr = {1, 9, 10, 12};

        for (int num : arr) {
            if (isNeon(num)) {
                System.out.println(num);
            }
        }
    }
}
