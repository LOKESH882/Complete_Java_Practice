package com.jsp.arrayQuestions;


import java.util.Arrays;

public class NeonEleIntoNewArray {

    public static boolean isNeon(int n) {
        int sq = n * n;
        int sum = 0;

        while (sq != 0) {
            sum += sq % 10;
            sq /= 10;
        }
        return sum == n;
    }
    
    public static int[] neonEleIntoNewArray(int[]a){
		int cnt=0;
		
		for(int i=0;i<a.length;i++) {
			if(isNeon(a[i])) {
				cnt++;
			}
		}
		int[]res=new int[cnt];
		int index=0;
		for(int i=0;i<a.length;i++) {
			if(isNeon(a[i])) {
				res[index]=a[i];
				index++;
			}
		}
		return res;
	}

    public static void main(String[] args) {
        int[] arr = {1, 9, 10, 12};

       System.out.println(Arrays.toString(neonEleIntoNewArray(arr)));
    }
}