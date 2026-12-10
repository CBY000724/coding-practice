package com.cby.day20260806.controlex;

public class Class278_06 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);

		System.out.print("달 입력: ");
		int a = Integer.parseInt(sc.nextLine());

		switch (a) {
		case 1:
		case 3:
		case 5:
		case 7:
		case 8:
		case 10:
		case 12:
			System.out.println("31일");
			break;
		case 4:
		case 6:
		case 9:
		case 11:
			System.out.println("30일");
			break;
		case 2:
			System.out.println("28일");
			break;
		default:
			System.out.println("1~12사이의 숫자를 입력하세요");
		}
		
		sc.close();
	}

}
