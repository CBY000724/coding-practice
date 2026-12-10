package com.cby.day20260813.forpreview;

public class For394_01_03 {

	public static void main(String[] args) {
		for (int i = 0; i < 7; i++) {
			for (int k = 0; k < 6 - i; k++) {
				System.out.print(" ");
			}
			for (int j = 0; j <= i; j++) {
				System.out.print("*");
			}
			System.out.println();
		}
		

	}

}
