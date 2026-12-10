package com.cby.day20260811.controller.preview;

public class Controller342_04 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		String str = "";
		int menu = 0;
		int money = 0;
		
		while(menu != 6) {
			System.out.println("메뉴: 1.사이다 700 2.콜라 500 3.환타 350 4.100투입 5.500투입 6.반환");
			menu = Integer.parseInt(sc.nextLine());
			switch(menu) {
			case 1:
				if(money >= 700) {
					str = str + "사이다 ";
					money = money - 700;
					System.out.println(money+"원");
				} else {
					System.out.println("잔액이 부족합니다");
				}
				break;
			case 2:
				if(money >= 500) {
					str = str + "콜라 ";
					money = money - 500;
					System.out.println(money+"원");
				} else {
					System.out.println("잔액이 부족합니다");
				}
				break;
			case 3:
				if(money >= 350) {
					str = str + "환타 ";
					money = money - 350;
					System.out.println(money+"원");
				} else {
					System.out.println("잔액이 부족합니다");
				}
				break;
			case 4:
				money = money + 100;
				System.out.println(money+"원");
				break;
			case 5:
				money = money + 500;
				System.out.println(money+"원");
				break;
			case 6:
				System.out.println(String.format("%d원 반환되었습니다",money));
				break;
			}
		}
		
		int m1000 = money / 1000;
		money = money % 1000;
		
		int m500 = money / 500;
		money = money % 500;
		
		int m100 = money / 100;
		money = money % 100;
		
		int m50 = money / 50;
		
		System.out.println(str + String.format("천원짜리 %d개 오백원짜리 %d개 백원짜리 %d개 오십원짜리 %d개",
				m1000,m500,m100,m50));
		
		sc.close();

	}

}
