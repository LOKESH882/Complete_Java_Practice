package com.jsp.arrayQuestions;

public class StrongNumberArray {

    public static int fact(int n) {
        int f = 1;
        while (n > 0) {
            f *= n;
            n--;
        }
        return f;
    }

    public static boolean isStrong(int n) {
        int temp = n, sum = 0;

        while (n != 0) {
            int r = n % 10;
            sum += fact(r);
            n /= 10;
        }
        return sum == temp;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 145, 123};

        for (int num : arr) {
            if (isStrong(num)) {
                System.out.println(num);
            }
        }
    }
}
