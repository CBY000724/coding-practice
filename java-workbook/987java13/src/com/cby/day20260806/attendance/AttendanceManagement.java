package com.cby.day20260806.attendance;
class Attendance {
	public static final int ATTENDANCE = 0;
	public static final int ABSENCE = 1;
	public static final int LATE = 2;
	public static final int EARLY_LEAVE = 3;
	public static final int OUTING = 4;
	public static final int SICK_LEAVE = 5;
	public static final int PUBLIC_LEAVE = 6;
}

public class AttendanceManagement {
	public static void main(String[] args) {
		int student1 = 0;
		int student2 = Attendance.ATTENDANCE;
		switch(student2) {
		case Attendance.ATTENDANCE:
			System.out.println("출석");
			break;
		case Attendance.ABSENCE:
			System.out.println("출석");
			break;
		case Attendance.LATE:
			System.out.println("결석");
			break;
		case Attendance.EARLY_LEAVE:
			System.out.println("지각");
			break;
		case Attendance.OUTING:
			System.out.println("외출");
			break;
		case Attendance.SICK_LEAVE:
			System.out.println("조퇴");
			break;
		case Attendance.PUBLIC_LEAVE:
			System.out.println("병결");
			break;
			default:
				System.out.println("알 수 없는 상태");
				break;
		}

	}

}
