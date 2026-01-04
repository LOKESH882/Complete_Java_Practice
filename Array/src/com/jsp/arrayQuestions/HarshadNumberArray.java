package com.jsp.arrayQuestions;

public class HarshadNumberArray {

    public static boolean isHarshad(int n) {
        int temp = n, sum = 0;

        while (n != 0) {
            sum += n % 10;
            n /= 10;
        }
        return temp % sum == 0;
    }

    public static void main(String[] args) {
        int[] arr = {18, 21, 27, 19};

        for (int num : arr) {
            if (isHarshad(num)) {
                System.out.println(num);
            }
        }
    }
}
