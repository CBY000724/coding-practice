package com.cby.day20260813.AttendanceBook;

enum Attendance {
	ATTENDANCE, ABSENCE, LATE, EARLY_LEAVE, OUTING, SICK_LEAVE, PUBLIC_LEAVE
}

public class AttendanceBookex {
	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);

		Attendance[] students = new Attendance[10];
		String menu = "";

		while (!menu.equals("6")) {
			System.out.print("1.전체 출석사항 2.학생 출결상태 변경 6.프로그램 종료");
			menu = sc.nextLine();
			switch (menu) {
			case "1":
				System.out.println("전체 출석사항");
				for (int i = 0; i < students.length; i++) {
					String space = "";
					if (students[i] == null) {
						space = "미입력";
					} else {
						switch (students[i]) {
						case ATTENDANCE:
							space = "출석";
							break;
						case ABSENCE:
							space = "결석";
							break;
						case LATE:
							space = "지각";
							break;
						case EARLY_LEAVE:
							space = "조퇴";
							break;
						case OUTING:
							space = "외출";
							break;
						case SICK_LEAVE:
							space = "병결";
							break;
						case PUBLIC_LEAVE:
							space = "공결";
							break;
						default:
							space = "알 수 없는 상태";
							break;
						}
					}
					System.out.println(String.format("%d번째 학생의 출석 상태: %s",i + 1,space));
				}
				break;
			case "2":
				System.out.print("학생번호 입력(1 ~ 10): ");
				int studentInput = Integer.parseInt(sc.nextLine());
				int studentNumber = studentInput - 1;
				if(studentNumber >= 0 && studentNumber < students.length) {
					System.out.println("변경할 상태를 선택하세요");
					System.out.print("0.출석 1.결석 2.지각 3.조퇴 4.외출 5.병결 6.공결 >> ");
					int statusInput = Integer.parseInt(sc.nextLine());
					if(statusInput >= 0 && statusInput < Attendance.values().length) {
						students[studentNumber] = Attendance.values()[statusInput];
						System.out.println("학생 "+(studentNumber + 1)+"의 출석 상태가 변경되었습니다.");
					} else {
						System.out.println("잘못된 상태 번호입니다.");
					}
				} else {
					System.out.println("잘못된 학생 번호입니다.");
				}
				break;
			case "6":
				System.out.println("프로그램을 종료합니다.");
				break;
				default:
					System.out.println("잘못된 선택입니다. 다시 시도하세요.");
					break;
			}
		}
		sc.close();

	}

}
