package com.cby.day20260812.controllerex;

public class Controller346_02 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);

		boolean student[] = new boolean[50];
		String menu = "";
		String status = "";

		while (!menu.equals("6")) {
			System.out.println("메뉴:");
			System.out.println("1.전체 출석사항 2.결석자 추가 3.출석자 추가 6.프로그램 종료");
			menu = sc.nextLine();
			switch (menu) {
			case "1":
				for (int i = 0; i < student.length; i++) {
					if (student[i] == true) {
						status = "출석";
					} else {
						status = "결석";
					}
					System.out.println(String.format("%d번 학생의 출석 사항은 %s입니다", i + 1, status));
				}
				break;
			case "2":
				System.out.println("결석한 학생의 번호 입력");
				int absnum = Integer.parseInt(sc.nextLine());
				student[absnum - 1] = false;
				break;
			case "3":
				System.out.println("출석한 학생의 번호 입력");
				int attnum = Integer.parseInt(sc.nextLine());
				student[attnum - 1] = true;
				break;
			case "6":
				System.out.println("시스템을 종료합니다");
				break;
			default:
				System.out.println("잘못된 숫자 입력");
				break;
			}
		}
		sc.close();

	}

}
