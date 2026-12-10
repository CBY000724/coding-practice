package com.cby.day20260803.control.preview;

public class control275_03_1 {

	public static void main(String[] args) {
		int input = 0;
		int a = 5;
		int b = 7;
		
		if (input == 0) {
			a = a + 2;
		} else if (input == 1) {
			b = b + 4;
		} else if (input == 2) {
			a = a + b;
		} else {
			b = b + 5;
		}
		System.out.println(String.format("a: %d, b: %d", a, b));

	}

}
