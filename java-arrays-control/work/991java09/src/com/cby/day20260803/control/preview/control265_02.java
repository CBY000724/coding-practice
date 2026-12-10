package com.cby.day20260803.control.preview;

public class control265_02 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		System.out.print("숫자 입력: ");
		int input = Integer.parseInt(sc.nextLine());
		
		if (input > 10) {
			System.out.println("10보다 크다");
		} else {
			System.out.println("10보다 작다");
		}
		
		sc.close();

	}

}
