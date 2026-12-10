package com.cby.day20260812.controllerex;

public class Controller346_04 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);

		String str = "";
		String menu = "";
		int money = 0;

		while (!menu.equals("6")) {
			System.out.println("메뉴:");
			System.out.println("1.사이다 700 2.콜라 500 3.환타 350 4.100투입 5.500투입 6.반환");
			menu = sc.nextLine();
			
			switch (menu) {
			case "1":
				if (money >= 700) {
					str = str + "사이다 ";
					money = money - 700;
					System.out.println(money+"원");
				} else {
					System.out.println("잔돈 부족");
				}
				break;
			case "2":
				if (money >= 500) {
					str = str + "콜라 ";
					money = money - 500;
					System.out.println(money+"원");
				} else {
					System.out.println("잔돈 부족");
				}
				break;
			case "3":
				if (money >= 350) {
					str = str + "환타 ";
					money = money - 350;
					System.out.println(money+"원");
				} else {
					System.out.println("잔돈 부족");
				}
				break;
			case "4":
				money = money + 100;
				System.out.println(money+"원");
				break;
			case "5":
				money = money + 500;
				System.out.println(money+"원");
				break;
			case "6":
				System.out.println(String.format("%d원 반환되었습니다", money));
				break;
			default:
				System.out.println("잘못된 번호 입력");
				break;
			}
		}
		
		int money1000 = money / 1000;
		money = money % 1000;
		
		int money500 = money / 500;
		money = money % 500;
		
		int money100 = money / 100;
		money = money % 100;
		
		int money50 = money / 50;
		money = money % 50;
		
		System.out.println(str + String.format("천원짜리 %d개 오백원짜리 %d개 백원짜리 %d개 오십원짜리 %d개",
				money1000, money500, money100, money50));
		
		sc.close();
	}

}
