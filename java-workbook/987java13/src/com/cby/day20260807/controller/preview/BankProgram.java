package com.cby.day20260807.controller.preview;

public class BankProgram {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);

		String menu = "9";
		int account = 0;

		while (!menu.equals("0")) {
			System.out.println("메뉴: 1.입금 2.출금 3.조회 0.종료");
			menu = sc.nextLine();
			System.out.println(menu);
			switch (menu) {
			case "1":
				System.out.print("입금액을 입력하세요.");
				int a = Integer.parseInt(sc.nextLine());
				account = account + a;
				break;
			case "2":
				System.out.print("출금액을 입력하세요.");
				int b = Integer.parseInt(sc.nextLine());
				account = account - b;
				break;
			case "3":
				System.out.println(String.format("현재 잔액은 %d원 입니다.", account));
				break;
			case "0":
				System.out.println("종료합니다.");
				break;
			}

		}
		sc.close();

	}

}
