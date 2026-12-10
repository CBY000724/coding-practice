package com.cby.day20260803.control.preview;

public class control258_06 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		System.out.print("숫자를 입력하세요: ");
		int x = Integer.parseInt(sc.nextLine());
		
		if (x <= 5) {
			x = x + 15;
		} else {
			x = x +5;
		}
		System.out.println(x);
		
		sc.close();

	}

}
