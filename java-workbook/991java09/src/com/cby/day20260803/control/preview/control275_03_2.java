package com.cby.day20260803.control.preview;

public class control275_03_2 {

	public static void main(String[] args) {
		int input = 0;
		int a = 5;
		int b = 7;

		switch (input) {
		case 0:
			a = a + 2;
			break;
		case 1:
			b = b + 4;
			break;
		case 2:
			a = a + b;
			break;
		default:
			b = b + 5;
			break;
		}
		System.out.println(String.format("a: %d, b: %d", a, b));

	}

}
