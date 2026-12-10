package com.cby.day20260811.controller.preview;

public class Controller342_01 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);

		int account = 0;
		String a = "";

		while (!a.equals("0")) {
			System.out.println("메뉴: 1.입금 2.출금 3.조회 0.종료");
			a = sc.nextLine();
			switch (a) {
			case "1":
				System.out.println("입금액을 입력하세요.");
				int in = Integer.parseInt(sc.nextLine());
				account = account + in;
				break;
			case "2":
				System.out.println("출금액을 입력하세요.");
				int out = Integer.parseInt(sc.nextLine());
				account = account - out;
				break;
			case "3":
				System.out.println("현재 잔액은 " + account + "원 입니다.");
				break;
			case "0":
				System.out.println("종료합니다.");
				break;
			default:
				System.out.println("잘못된 입력입니다. 메뉴를 다시 선택해주세요.");
				break;

			}
		}

		sc.close();

	}

}
