package com.cby.day20260806.loop.preview;

public class Loop324_10a {

	public static void main(String[] args) {
		int[] a = {1, 2, 3};
		int n = a.length;
		
		int[] b = new int[n*2];
		
		for(int i = 0; i < b.length;i++) {
			if(i < n) {
				b[i] = a[i];
			} else {
				b[i] = a[2 * n - 1 - i];
			}
		}
		
		for(int num : b) {
			System.out.print(num + " ");
		}

	}

}
