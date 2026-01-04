package com.jsp.arrayQuestions;


import java.util.Arrays;

public class StrongEleIntoNewArray {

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

    public static int[] strongEleIntoNewArray(int[]a){
		int cnt=0;
		
		for(int i=0;i<a.length;i++) {
			if(isStrong(a[i])) {
				cnt++;
			}
		}
		int[]res=new int[cnt];
		int index=0;
		for(int i=0;i<a.length;i++) {
			if(isStrong(a[i])) {
				res[index]=a[i];
				index++;
			}
		}
		return res;
	}
    
    public static void main(String[] args) {
        int[] arr = {1, 2, 145, 123};

      System.out.println(Arrays.toString(strongEleIntoNewArray(arr)));
    }
}