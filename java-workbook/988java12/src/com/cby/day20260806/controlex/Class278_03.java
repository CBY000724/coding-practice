package com.cby.day20260806.controlex;

public class Class278_03 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);

		System.out.print("숫자입력: ");
		int input = Integer.parseInt(sc.nextLine());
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

		sc.close();

	}

}
