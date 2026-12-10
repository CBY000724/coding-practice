package com.cby.day20260806.loop.preview;

public class Loop324_10b {

	public static void main(String[] args) {
		int a[] = {7, 9, 21, 15, 23};
		int n = a.length;
		int b[] = new int[n * 2];
		
		for(int i = 0;i<n;i++) {
			b[i] = a[n - 1 - i];
		}
		
		for(int i = 0; i < n; i++) {
			b[n + i] = a[i];
		}
		
		for(int num : b) {
			System.out.print(num + " ");
		}
		

	}

}
