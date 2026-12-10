package com.cby.day20260812.controllerex;

class AttendanceStatus {
	public static final int ATTENDANCE = 0;
	public static final int ABSENCE = 1;
	public static final int LATE = 2;
	public static final int EARLY_LEAVE = 3;
	public static final int OUTING = 4;
	public static final int SICK_LEAVE = 5;
	public static final int PUBLIC_LEAVE = 6;

	public static final String[] STATUS_NAMES = { "출석", "결석", "지각", "조퇴", "외출", "병결", "공결" };
}

public class AttendanceBookEx {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		int students[] = new int[5];
		String input = "";

		for (int i = 0; i < students.length; i++) {
			students[i] = AttendanceStatus.ATTENDANCE;
		}
		

		while (!input.equals("6")) {
			System.out.println("\n=== 출석 관리 프로그램 ===");
			System.out.println("1. 전체 출석사항 출력");
			System.out.println("2. 학생 출결상태 변경");
			System.out.println("3. 개별 학생 출석 확인");
			System.out.println("6. 프로그램 종료");
			System.out.print("메뉴 선택 >> ");
			input = sc.nextLine();

			switch (input) {
			case "1":
				System.out.println("\n=== 전체 출석사항 ===");
				for (int i = 0; i < students.length; i++) {
					String status = AttendanceStatus.STATUS_NAMES[students[i]];
					System.out.println((i + 1) + "번째 학생의 출석 상태: " + status);
				}
				break;
			case "2":
				System.out.print("변경할 학생 번호를 입력하세요(1 ~ 5): ");
				int studentNumber = Integer.parseInt(sc.nextLine());
				int studentIndex = studentNumber - 1;
				if (studentIndex >= 0 && studentIndex < students.length) {
					System.out.println("현재 상태: " + AttendanceStatus.STATUS_NAMES[students[studentIndex]]);
					System.out.println("변경할 상태를 선택하세요:");
					System.out.println("0.출석 1.결석 2.지각 3.조퇴 4.외출 5.병결 6.공결 >> ");
					int status = Integer.parseInt(sc.nextLine());
					
					if (status >= 0 && status <= 6) {
						students[studentIndex] = status;
						System.out.println(studentNumber + "번째 학생의 출석 상태가 " + AttendanceStatus.STATUS_NAMES[status]
								+ "(으)로 변경되었습니다");
					} else {
						System.out.println("0 ~ 6번 숫자를 입력해주세요");
					}
				} else {
					System.out.println("1 ~ 5 사이의 숫자를 입력해주세요");
				}
				break;
			case "3":
				System.out.print("확인할 학생 번호를 입력하세요(1 ~ 5): ");
				int find = Integer.parseInt(sc.nextLine());
				int findIndex = find - 1;
				if (findIndex >= 0 && findIndex < students.length) {
					String status = AttendanceStatus.STATUS_NAMES[students[findIndex]];
					System.out.println(find + "번째 학생의 출석 상태: " + status);
					switch (students[findIndex]) {
					case AttendanceStatus.ATTENDANCE:
						System.out.println("출석");
						break;
					case AttendanceStatus.ABSENCE:
						System.out.println("결석");
						break;
					case AttendanceStatus.LATE:
						System.out.println("지각");
						break;
					case AttendanceStatus.EARLY_LEAVE:
						System.out.println("조퇴");
						break;
					case AttendanceStatus.OUTING:
						System.out.println("외출");
						break;
					case AttendanceStatus.SICK_LEAVE:
						System.out.println("병결");
						break;
					case AttendanceStatus.PUBLIC_LEAVE:
						System.out.println("공결");
						break;
					default:
						System.out.println("알 수 없는 상태");
						break;
					}
				} else {
					System.out.println("잘못된 학생 번호입니다");
				}
				break;
			case "6":
				System.out.println("프로그램을 종료합니다");
				break;
			}
		}
		
		sc.close();

	}

}
