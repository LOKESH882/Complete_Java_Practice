package com.jsp.arrayQuestions;

import java.util.Arrays;

public class EvilEleIntoNewArray {

    // check evil number
    public static boolean isEvil(int n) {
        int count = 0;

        while (n > 0) {
            if (n % 2 == 1) {
                count++;
            }
            n = n / 2;
        }
        return count % 2 == 0;
    }

    // store evil elements into new array
    public static int[] evilEleIntoNewArray(int[] a) {
        int cnt = 0;

        for (int i = 0; i < a.length; i++) {
            if (isEvil(a[i])) {
                cnt++;
            }
        }

        int[] res = new int[cnt];
        int index = 0;

        for (int i = 0; i < a.length; i++) {
            if (isEvil(a[i])) {
                res[index] = a[i];
                index++;
            }
        }
        return res;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 5, 7, 10};

        System.out.println(Arrays.toString(evilEleIntoNewArray(arr)));
    }
}