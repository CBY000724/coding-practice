package com.cby.day20260806.controlex;

public class Class278_02 {

	public static void main(String[] args) {
		int c = 1;

		if (c == 1) {
			System.out.println("일");
		} else if (c == 2) {
			System.out.println("이");
		} else if (c == 3) {
			System.out.println("삼");
		} else if (c == 4) {
			System.out.println("사");
		} else if (c == 5) {
			System.out.println("오");
		} else {
			System.out.println("1~5사이의 숫자 입력");
		}

		switch (c) {
		case 1:
			System.out.println("일");
			break;
		case 2:
			System.out.println("이");
			break;
		case 3:
			System.out.println("삼");
			break;
		case 4:
			System.out.println("사");
			break;
		case 5:
			System.out.println("오");
			break;
		default:
			System.out.println("1~5사이의 숫자 입력");
			break;
		}

	}

}
