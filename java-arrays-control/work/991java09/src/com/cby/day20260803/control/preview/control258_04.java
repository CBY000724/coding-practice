package com.cby.day20260803.control.preview;

public class control258_04 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		System.out.print("첫번째 숫자를 입력하세요: ");
		int a = Integer.parseInt(sc.nextLine());
		System.out.print("두번째 숫자를 입력하세요: ");
		int b = Integer.parseInt(sc.nextLine());
		
		if (b % a == 0) {
			System.out.println(String.format("%d은(는) %d의 약수입니다", a, b));
		} else {
			System.out.println(String.format("%d은(는)"
					+ " %d의 약수가 아닙니다", a, b));
		}

		sc.close();
	}

}
