package com.cby.day20260810.loop.preview;

public class Loop333_06 {

	public static void main(String[] args) {
		int[] a = {12, 1, 51, 3, 6, 8, 5};
		int max = a[0];
		int min = a[0];
		
		for(int i = 0;i<a.length;i++) {
			if(a[i] > max ) {
				max = a[i];
			}
			if(a[i] < min) {
				min = a[i];
			}
		}
		System.out.println(max+min);
		

	}

}
