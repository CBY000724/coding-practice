package com.cby.day20260806.controlex;

public class Class290_11 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);

		System.out.println("신체 사이즈 측정");
		System.out.println("1. 한국 사이즈, 2. 목둘레, 3. 가슴둘레, 4. 팔길이, 5. 허리둘레");
		System.out.print("입력할 항목의 번호를 입력: ");
		int type = Integer.parseInt(sc.nextLine());

		System.out.print("수치 입력: ");
		int size = Integer.parseInt(sc.nextLine());

		switch (type) {
		case 1:
			if (size < 90) {
				System.out.println("잘못된 수치 입력");
			} else if (size <= 95) {
				System.out.println("S");
			} else if (size <= 100) {
				System.out.println("M");
			} else if (size <= 105) {
				System.out.println("L");
			} else if (size <= 120) {
				System.out.println("XL");
			} else if (size > 120) {
				System.out.println("XXL");
			}
			break;
		case 2:
			if (size < 33) {
				System.out.println("잘못된 수치 입력");
			} else if (size <= 35) {
				System.out.println("S");
			} else if (size <= 37) {
				System.out.println("M");
			} else if (size <= 39) {
				System.out.println("L");
			} else if (size <= 42) {
				System.out.println("XL");
			} else if (size <= 45) {
				System.out.println("XXL");
			} else {
				System.out.println("잘못된 수치 입력");
			}
			break;
		case 3:
			if (size < 86) {
				System.out.println("잘못된 수치 입력");
			} else if (size <= 91) {
				System.out.println("S");
			} else if (size <= 102) {
				System.out.println("M");
			} else if (size <= 112) {
				System.out.println("L");
			} else if (size <= 122) {
				System.out.println("XL");
			} else if (size <= 132) {
				System.out.println("XXL");
			} else {
				System.out.println("잘못된 수치 입력");
			}
			break;
		case 4:
			if (size < 78) {
				System.out.println("잘못된 수치 입력");
			} else if (size <= 81) {
				System.out.println("S");
			} else if (size <= 84) {
				System.out.println("M");
			} else if (size <= 86) {
				System.out.println("L");
			} else if (size <= 89) {
				System.out.println("XL");
			} else if (size <= 91) {
				System.out.println("XXL");
			} else {
				System.out.println("잘못된 수치 입력");
			}
			break;
		case 5:
			if (size < 28) {
				System.out.println("잘못된 수치 입력");
			} else if (size <= 29) {
				System.out.println("S");
			} else if (size <= 31) {
				System.out.println("M");
			} else if (size <= 34) {
				System.out.println("L");
			} else if (size <= 37) {
				System.out.println("XL");
			} else if (size <= 40) {
				System.out.println("XXL");
			} else {
				System.out.println("잘못된 수치 입력");
			}
			break;
		default:
			System.out.println("1~5번 사이의 숫자를 입력하세요");
			break;

		}

		sc.close();

	}
}
