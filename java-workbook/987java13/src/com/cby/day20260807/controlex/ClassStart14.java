package com.cby.day20260807.controlex;

public class ClassStart14 {

	public static void main(String[] args) {
		int a = 0;

		if (a > 0) {
			System.out.println("a는 0보다 큽니다.");
		} else {
			System.out.println("a는 0보다 작습니다.");
		}

		// else if

		if (a > 0) {
			System.out.println("양수");
		} else if (a == 0) {
			System.out.println("0입니다.");
		} else if (a < 0) {
			System.out.println("0보다 작습니다.");
		} else {
			System.out.println("문제 발생");
		}

		// switch
		switch (a) {
		case 1:
			System.out.println("a는 1");
			break;
		case 0:
			System.out.println("a는 0");
			break;
		case -1:
			System.out.println("a는 -1");
			break;
		default:
			System.out.println("이외의 숫자를 입력하셨습니다.");
		}
	}

}
