package com.cby.day20260813.forex;

public class for396_03 {

	public static void main(String[] args) {
		for (int j = 0; j < 7; j++) {
			for (int i = 0; i < 6 - j; i++) {
				System.out.print(" ");
			}
			for (int i = 0; i < 1 + j; i++) {
				System.out.print("*");
			}
			System.out.println();
		}

	}

}
