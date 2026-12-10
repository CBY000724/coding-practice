package com.cby.day20260805.controlex;

public class Control266_02 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);

		System.out.print("숫자입력: ");
		int input = Integer.parseInt(sc.nextLine());

		if (input > 10) {
			System.out.println("10보다 크다");
		} else {
			System.out.println("10보다 작다");
		}
		System.out.println("종료");
		
		sc.close();
	}
}