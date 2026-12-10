package com.cby.day20260811.loopex;

public class Loop339_05 {

	public static void main(String[] args) {
		int[] a = { 12, 1, 5, 3, 6, 8, 5, 3 };
		int sum = 0;

		for (int i = 0; i < a.length; i++) {
			if (a[i] % 2 == 0) {
				sum = sum + a[i];
			}
		}
		System.out.println(sum);
		
		sum = 0;
		for(int i : a) {
			if(i % 2 == 0) {
				sum = sum + i;
			}
		}
		System.out.println(sum);

	}

}
