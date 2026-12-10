package com.cby.day20260803.control.preview;

public class control275_06 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		System.out.print("달 입력: ");
		int month = Integer.parseInt(sc.nextLine());
//		
//		switch (month) {
//		case 1:
//			System.out.println("31일");
//			break;
//		case 2:
//			System.out.println("28일");
//			break;
//		case 3:
//			System.out.println("31일");
//			break;
//		case 4:
//			System.out.println("30일");
//			break;
//		case 5:
//			System.out.println("31일");
//			break;
//		case 6:
//			System.out.println("30일");
//			break;
//		case 7:
//		case 8:
//			System.out.println("31일");
//			break;
//		case 9:
//			System.out.println("30일");
//			break;
//		case 10:
//			System.out.println("31일");
//			break;
//		case 11:
//			System.out.println("30일");
//			break;
//		case 12:
//			System.out.println("31일");
//			break;
//	}
		switch (month) {
		case 1: case 3: case 5: case 7: case 8: case 10: case 12:
			System.out.println("31일");
			break;
		case 4: case 6: case 9: case 11:
			System.out.println("30일");
			break;
		case 2:
			System.out.println("28일");
			break;
		default:
				System.out.println("1 ~ 12 사이의 숫자를 입력하세요");
				break;
		}
		sc.close();

}
}
