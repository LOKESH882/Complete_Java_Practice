package com.jsp.arrayQuestions;

import java.util.Arrays;

public class SunnyEleIntoNewArray {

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
    
    public static int[] sunnyEleIntoNewArray(int[]a){
		int cnt=0;
		
		for(int i=0;i<a.length;i++) {
			if(isSunny(a[i])) {
				cnt++;
			}
		}
		int[]res=new int[cnt];
		int index=0;
		for(int i=0;i<a.length;i++) {
			if(isSunny(a[i])) {
				res[index]=a[i];
				index++;
			}
		}
		return res;
	}

    public static void main(String[] args) {
        int[] arr = {3, 8, 15, 24, 35};

     System.out.println(Arrays.toString(sunnyEleIntoNewArray(arr)));
    }
}