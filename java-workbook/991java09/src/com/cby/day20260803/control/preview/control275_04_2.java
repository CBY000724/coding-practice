package com.cby.day20260803.control.preview;

public class control275_04_2 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		System.out.print("점수 입력: ");
		int a = Integer.parseInt(sc.nextLine());
		int b = a / 10;
		switch (b) {
		case 10: // 100점
		case 9: // 90 ~ 99점
			System.out.println("수");
			break;
		case 8: // 80 ~ 89점
			System.out.println("우");
			break;
		case 7: // 70 ~ 79점
			System.out.println("미");
			break;
		case 6: // 60 ~ 69점
			System.out.println("양");
			break;
		default: // 59점 이하
			System.out.println("가");
			break;
		}
		sc.close();

	}

}
