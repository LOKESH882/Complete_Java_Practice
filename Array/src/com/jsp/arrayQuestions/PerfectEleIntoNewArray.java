package com.jsp.arrayQuestions;

import java.util.Arrays;

public class PerfectEleIntoNewArray {

    // check perfect number
    public static boolean isPerfect(int n) {
        int sum = 0;

        for (int i = 1; i <= n / 2; i++) {
            if (n % i == 0) {
                sum += i;
            }
        }
        return sum == n && n != 0;
    }

    // store perfect elements into new array
    public static int[] perfectEleIntoNewArray(int[] a) {
        int cnt = 0;

        for (int i = 0; i < a.length; i++) {
            if (isPerfect(a[i])) {
                cnt++;
            }
        }

        int[] res = new int[cnt];
        int index = 0;

        for (int i = 0; i < a.length; i++) {
            if (isPerfect(a[i])) {
                res[index] = a[i];
                index++;
            }
        }
        return res;
    }

    public static void main(String[] args) {
        int[] arr = {6, 10, 28, 12, 496};

        System.out.println(Arrays.toString(perfectEleIntoNewArray(arr)));
    }
}