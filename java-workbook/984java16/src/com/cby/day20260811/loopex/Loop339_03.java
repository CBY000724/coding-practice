package com.cby.day20260811.loopex;

public class Loop339_03 {

	public static void main(String[] args) {
		int[] a = new int[100];

		for (int i = 0; i < a.length; i++) {
			a[i] = i + 1;
			if (a[i] % 2 == 1) {
				continue;
			}
			System.out.println(a[i]);
		}

	}

}
