/*
ID: anuthakur
LANG: JAVA
TASK: Just Stalling
*/
//package test;
import java.util.Scanner;
import java.util.Arrays;

public class JustStalling1 {

	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		int N = in.nextInt();
		int [] cowHeight = new int [N];
		int [] stallHeight = new int [N];
		long max = 1;
		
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
		
		Arrays.sort(cowHeight);
		Arrays.sort(stallHeight);
		int [] p = new int [N];
		
		if (cowHeight[N-1] > stallHeight[N-1]) {
			max = 0;
		}
		else {
			for (int i = 0; i < N; i++) {
				p[i] = 0;
				for (int j = N-1; j >= 0; j--) {
					if (cowHeight[i] <= stallHeight[j]) {
						p[i]++;
					}
					else {
						break;
					}
				}
			}
			//ArrayHelper.print(p);
			for (int i = N-1; i >= 0; i--) {
				for (int j = i-1; j >= 0; j--) {
					p[j]--;
				}
			}
			//ArrayHelper.print(p);

			for (int i = 0; i < N; i++) {
				if (p[i] <= 0) {
					max = 0;
					break;
				}
				else {
					max *= p[i];
				}
			}
		}
		System.out.println(max);
		

	}

	static class ArrayHelper {
		
		public static void print(int [] arr) {
			for (int i = 0; i < arr.length; i++) {
				System.out.println(arr[i]);
			}
		}
	}
}
