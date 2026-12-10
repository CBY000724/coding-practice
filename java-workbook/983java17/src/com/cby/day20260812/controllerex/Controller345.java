package com.cby.day20260812.controllerex;

public class Controller345 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		String inputString = "9";
		while(!inputString.equals("0")) {
			System.out.println("전체메뉴:1.메뉴 2.메뉴 3.메뉴 0.종료");
			inputString = sc.nextLine();
			switch(inputString) {
			case "1":
				System.out.println("메뉴1번 관련작업");
				break;
			case "2":
				System.out.println("메뉴2번 관련작업");
				break;
			case "3":
				System.out.println("메뉴3번 관련작업");
				break;
			case "0":
				System.out.println("메뉴 종료");
				break;
			default:
				System.out.println("잘못된 입력");
			}
		}
		System.out.println("프로그램 종료");
		
		sc.close();
	}

}
