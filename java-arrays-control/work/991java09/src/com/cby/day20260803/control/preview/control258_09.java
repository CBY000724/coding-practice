package com.cby.day20260803.control.preview;

public class control258_09 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		System.out.print("숫자를 입력하세요: ");
		int num = Integer.parseInt(sc.nextLine());
		
		if (num > 10) {
			System.out.println("10보다 크다");
		} else {
			System.out.println("10보다 작거나 같다");
		}
		sc.close();
		
	}

}
