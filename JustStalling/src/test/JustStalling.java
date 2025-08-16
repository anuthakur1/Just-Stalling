/*
ID: anuthakur
LANG: JAVA
TASK: Just Stalling
*/
package test;

import java.util.Scanner;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class JustStalling {
	static int [] cowHeight;
	static int [] stallHeight;
	static int max = 0;

	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		int N = in.nextInt();
		cowHeight = new int [N];
		stallHeight = new int [N];
		
		for (int i = 0; i < N; i++) {
			if (in.hasNextInt()) {
				cowHeight[i] = in.nextInt();
			}
		}
		
		for (int i = 0; i < N; i++) {
			if (in.hasNextInt()) {
				stallHeight[i] = in.nextInt();
			}
		}
		
		genPerm(N);
		System.out.println(max);
		
	}
	
	private static void checkPerm(int[] arr)  {
		boolean success = true;
		for (int i = 0; i < cowHeight.length && success; i++) {
			if (cowHeight[arr[i]-1] > stallHeight[i]) {
				success = false;
			}
		}
		if (success) {
			max++;
		}
	}
	
	private static void printPerm(int[] arr) {
		for (int i = 0; i < arr.length; i++) {
			System.out.print(arr[i] + " ");
		}
		System.out.println();
	}

	private static void swap(int[] arr, int i, int j) {
		int tmp = arr[i];
		arr[i] = arr[j];
		arr[j] = tmp;
	}

    private static boolean hasNext(int[] a) {
        int n = a.length;

        // find rightmost element a[k] that is smaller than element to its right
        int k; 
        for (k = n-2; k >= 0; k--)
            if (a[k] < a[k+1]) break;
        if (k == -1) return false;

        // find rightmost element a[j] that is larger than a[k]
        int j = n-1;
        while (a[k] > a[j])
            j--;
        swap(a, j, k);

        for (int r = n-1, s = k+1; r > s; r--, s++)
            swap(a, r, s);

        return true;
    }

    private static void genPerm(int n) {
    	
		int[] a = new int[n];
		for (int i = 0; i<n; i++)
			a[i] = i+1;

        // print permutations
		checkPerm(a);

        while (hasNext(a))
        	checkPerm(a);
    }

}
