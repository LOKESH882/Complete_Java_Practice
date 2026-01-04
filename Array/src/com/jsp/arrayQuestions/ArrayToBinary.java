package com.jsp.arrayQuestions;

public class ArrayToBinary {

    
    public static String convertToBinary(int n) {
        String binary = "";

        while (n != 0) {
            int r = n % 2;
            binary = r + binary;
            n = n / 2;
        }

        return binary;
    }

    public static void main(String[] args) {

        int[] arr = {5, 10, 15, 7};

        System.out.println("Array elements in Binary:");

        for (int num : arr) {
            System.out.println(num + " -> " + convertToBinary(num));
        }
    }
}
