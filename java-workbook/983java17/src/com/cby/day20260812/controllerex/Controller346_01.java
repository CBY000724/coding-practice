package com.cby.day20260812.controllerex;

public class Controller346_01 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		String menu = "";
		int account = 0;

		while (!menu.equals("0")) {
			System.out.println("전체메뉴: 1.입금 2.출금 3.조회 0.종료");
			menu = sc.nextLine();
			switch (menu) {
			case "1":
				System.out.println("입금액을 입력하세요");
				int in = Integer.parseInt(sc.nextLine());
				account = account + in;
				break;
			case "2":
				System.out.println("출금액을 입력하세요");
				int out = Integer.parseInt(sc.nextLine());
				account = account - out;
				break;
			case "3":
				System.out.println(String.format("현재 잔액은 %d원 입니다", account));
				break;
			case "0":
				System.out.println("종료합니다.");
				break;
			default:
				System.out.println("잘못된 숫자 입력");
				break;
			}
		}

		sc.close();

	}

}
