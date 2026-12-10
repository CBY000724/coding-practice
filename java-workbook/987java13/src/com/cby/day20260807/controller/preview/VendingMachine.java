package com.cby.day20260807.controller.preview;

public class VendingMachine {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);

		String menu = "9";
		int money = 0;
		String str = "";
		int a = 1;
		int b = 1;

		while (!menu.equals("6")) {
			System.out.println(String.format("남은돈 %d원", money));
			System.out.println("1.사이다 700 2.콜라 500 3.환타 350 4.100투입 5.500투입 6.반환");
			menu = sc.nextLine();
			switch (menu) {
			case "1":
				if (money >= 700) {
					str = str + "사이다 ";
					money = money - 700;
				} else {
					System.out.println("잔액 부족");
				}
				break;
			case "2":
				if (money >= 500) {
					str = str + "콜라 ";
					money = money - 500;
				} else {
					System.out.println("잔액 부족");
				}
				break;
			case "3":
				if (money >= 350) {
					str = str + "환타 ";
					money = money - 350;
				} else {
					System.out.println("잔액 부족");
				}
				break;
			case "4":
				money = money + 100;
				a++;
				break;
			case "5":
				money = money + 500;
				b++;
				break;
			case "6":
				System.out.println("반환 버튼을 눌렀습니다");
				break;
			default:
				System.out.println("잘못된 입력");
				break;
			}

		}
		int change = money;
		int change500 = change / 500;
		int change100 = (change % 500) / 100;

		System.out.println(String.format("%s오백원짜리 %d개 백원짜리 %d개", str, change500, change100));

		sc.close();

	}

}
