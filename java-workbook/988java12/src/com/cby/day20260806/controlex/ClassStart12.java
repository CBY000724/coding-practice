package com.cby.day20260806.controlex;

public class ClassStart12 {

	public static void main(String[] args) {
		// 1, 0, -1에 대한 음수 양수 출력 프로그램

		int number = -1;

		switch (number) {//double은 못들어옴
		case 0:
			System.out.println(0);
			break;
		case 1:
			System.out.println("양수");
			break;
		case -1:
			System.out.println("음수");
			break;
		default:
			System.out.println("범위에 벗어난 숫자입니다.");
		}

	}

}
