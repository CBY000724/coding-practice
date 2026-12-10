package com.cby.day20260812.controller.preview;

public class Controller349_07 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		String menu = "";
		
		
		while (!menu.equals("4")) {
			System.out.println("1.대인 2.청소년 3.소인/경로 4.종료");
			menu = sc.nextLine();
			switch (menu) {
			case "1":
				System.out.println("1.주간권 2.오후권 3.윈터야간권 4.2일권");
				String time = sc.nextLine();
				switch (time) {
				case "1":
					System.out.println("46000원 입니다");
					break;
				case "2":
					System.out.println("38000원 입니다");
					break;
				case "3":
					System.out.println("20000원 입니다");
					break;
				case "4":
					System.out.println("74000원 입니다");
					break;
				default:
					System.out.println("1 ~ 4번을 골라주세요");
					break;
				}
				break;
			case "2":
				System.out.println("1.주간권 2.오후권 3.윈터야간권 4.2일권");
				time = sc.nextLine();
				switch (time) {
				case "1":
					System.out.println("39000원 입니다");
					break;
				case "2":
					System.out.println("32000원 입니다");
					break;
				case "3":
					System.out.println("17000원 입니다");
					break;
				case "4":
					System.out.println("62000원 입니다");
					break;
				default:
					System.out.println("1 ~ 4번을 골라주세요");
					break;
				}
				break;
			case "3":
				System.out.println("1.주간권 2.오후권 3.윈터야간권 4.2일권");
				time = sc.nextLine();
				switch (time) {
				case "1":
					System.out.println("36000원 입니다");
					break;
				case "2":
					System.out.println("29000원 입니다");
					break;
				case "3":
					System.out.println("16000원 입니다");
					break;
				case "4":
					System.out.println("58000원 입니다");
					break;
				default:
					System.out.println("1 ~ 4번을 골라주세요");
					break;
				}
				break;
			case "4":
				System.out.println("종료합니다");
				break;
			}
		}
		
		sc.close();

	}

}
