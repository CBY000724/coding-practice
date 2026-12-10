package com.cby.day20260803.control.preview;

public class control265_03 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);

		System.out.print("숫자 입력: ");
		int input = Integer.parseInt(sc.nextLine());

		if (input > 0) {
			System.out.println("양수이다");
		} else {
			if (input == 0) {
				System.out.println("0과 같다");
			} else {
				System.out.println("음수이다");
			}
		}
		sc.close();

	}

}
