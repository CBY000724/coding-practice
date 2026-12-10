package com.cby.day20260806.loop.preview;

public class Loop324_06 {

	public static void main(String[] args) {
		int a[] = {12, 1, 51, 3, 6, 8, 5};
		
		int max = a[0];
		int min = a[0];
		
		
		for (int i = 1; i < a.length;i++) {
			if(a[i] > max) {
				max = a[i];
			}
			if(a[i] < min) {
				min = a[i];
			}
		}
		int sum = max + min;
		System.out.println(sum);

	}

}
