package com.cby.day20260814.classex;

public class Class29_01 {
	public static void triangle1() {
		for (int i = 1; i <= 5; i++) {
			for (int j = 1; j <= i; j++) {
				System.out.print("*");
			}
			System.out.println();
		}
	}

	public static void triangle2() {
		for (int i = 5; i >= 1; i--) {
			for (int j = 1; j <= i; j++) {
				System.out.print("*");
			}
			System.out.println();
		}
	}

	public static void triangle3() {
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

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);

		System.out.print("삼각형 선택 1, 2, 3: ");
		int choice = Integer.parseInt(sc.nextLine());

		switch (choice) {
		case 1:
			triangle1();
			break;
		case 2:
			triangle2();
			break;
		case 3:
			triangle3();
			break;
		default:
			System.out.println("잘못된 번호");
			break;

		}
		sc.close();

	}

}
