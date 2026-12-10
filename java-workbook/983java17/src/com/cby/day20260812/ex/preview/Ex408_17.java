package com.cby.day20260812.ex.preview;

public class Ex408_17 {

	public static void main(String[] args) {
		int[] a = new int[100];

		for (int i = 0; i < a.length; i++) {
			a[i] = i;
		}

		for (int i = 2; i <= 50; i++) {
			for (int j = i * 2; j < a.length; j = j + i) {
				a[j] = 0;
			}
		}

		for (int i = 2; i < a.length; i++) {
			if (a[i] != 0) {
				System.out.print(a[i] + " ");
			}
		}

	}

}
