package com.cby.day20260807.controller.preview;

public class AttendanceProgram {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);

		boolean student[] = new boolean[50];
		String menu = "9";

		while (!menu.equals("4")) {
			System.out.println("메뉴:");
			System.out.println("1.전체 출석사항 2.결석자 추가 3.출석자 추가 4.프로그램 종료");
			menu = sc.nextLine();

			switch (menu) {
			case "1":
				for (int i = 0; i < student.length; i++) {
					String status = student[i] ? "출석" : "결석";
					System.out.println((i + 1) + "번 학생의 출석 사항은 " + status + "입니다.");
				}
				break;
			case "2":
				System.out.print("결석한 학생의 번호 입력: ");
				int absnum = Integer.parseInt(sc.nextLine());
				student[absnum - 1] = false;
				break;
			case "3":
				System.out.print("출석한 학생의 번호 입력: ");
				int attnum = Integer.parseInt(sc.nextLine());
				student[attnum - 1] = true;
				break;
			case "4":
				System.out.println("프로그램을 종료합니다.");
				break;
			default:
				System.out.println("잘못된 숫자 입력");
			}
		}
		
		sc.close();

	}

}
