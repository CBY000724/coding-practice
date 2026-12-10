package com.cby.day20260806.loop.preview;

public class Loop324_03 {

	public static void main(String[] args) {
		int[] a = new int[100];

		for (int i = 0; i < a.length; i++) {
			a[i] = i + 1;
		}

		for (int i = 0; i < a.length; i++) {
			if (i % 2 == 0) {
				System.out.println("인덱스" + i + "의 값:" + a[i]);
			}
		}
	}

}
