package com.jsp.arrayQuestions;

public class SunnyNumberArray {

    public static boolean isSunny(int n) {
        int x = n + 1;
        int i = 1;
        while (i * i <= x) {
            if (i * i == x)
                return true;
            i++;
        }
        return false;
    }

    public static void main(String[] args) {
        int[] arr = {3, 8, 15, 24, 35};

        for (int num : arr) {
            if (isSunny(num)) {
                System.out.println(num);
            }
        }
    }
}
