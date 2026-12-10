package com.cby.day20260810.loopcontrolex;

public class LoopControl325_05 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);

//		for(;;) {
//			System.out.print("종료 입력시 프로그램 종료");
//			String str = sc.nextLine();
//			if(str.equals("종료")) {
//				System.out.println("프로그램 종료");
//				break;
//			}
//		}

//		while (true) {
//			System.out.print("종료 입력시 프로그램 종료");
//			String str = sc.nextLine();
//			if (str.equals("종료")) {
//				System.out.println("프로그램 종료");
//				break;
//			}
//		}

		do {
			System.out.print("종료 입력시 프로그램 종료");
			String str = sc.nextLine();
			if (str.equals("종료")) {
				System.out.println("프로그램 종료");
				break;
			}
		} while (true);

		sc.close();

	}
}
