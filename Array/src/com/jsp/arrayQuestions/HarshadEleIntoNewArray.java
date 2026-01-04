package com.jsp.arrayQuestions;

import java.util.Arrays;

public class HarshadEleIntoNewArray {

    public static boolean isHarshad(int n) {
        int temp = n, sum = 0;

        while (n != 0) {
            sum += n % 10;
            n /= 10;
        }
        return temp % sum == 0;
    }
    
    public static int[] harshadEleIntoNewArray(int[]a){
		int cnt=0;
		
		for(int i=0;i<a.length;i++) {
			if(isHarshad(a[i])) {
				cnt++;
			}
		}
		int[]res=new int[cnt];
		int index=0;
		for(int i=0;i<a.length;i++) {
			if(isHarshad(a[i])) {
				res[index]=a[i];
				index++;
			}
		}
		return res;
	}

    public static void main(String[] args) {
        int[] arr = {18, 21, 27, 19};

        System.out.println(Arrays.toString(harshadEleIntoNewArray(arr)));
    }
}