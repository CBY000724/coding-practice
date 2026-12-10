package com.cby.day20260804.logic.preview;

public class Logic287_02_03 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		System.out.print("숫자입력: ");
		int a = Integer.parseInt(sc.nextLine());
		
		if (a < 5 || a > 9) {
			System.out.println("true");
		} else {
			System.out.println("false");
		}
		
		
		if (!(a >= 5 && a <= 9)) {
			System.out.println("true");
		} else {
			System.out.println("false");
		}
		
		sc.close();

	}

}
