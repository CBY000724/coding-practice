package com.cby.day20260804.arrayex;
class Student {
	public static int totalCount;
	public String name;
	public int score;
}

public class StudentEx {

	public static void main(String[] args) {
		// 학생관리 프로그램을 객체 배열로 만들어보자.
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		Student.totalCount = 3;
		
		Student students[] = new Student[Student.totalCount];
		
		//사용자 입력
		students[0] = new Student();
		System.out.println("0번째 학생정보 입력");
		System.out.print("이름: ");
		students[0].name = sc.nextLine();
		System.out.print("점수: ");
		students[0].score = Integer.parseInt(sc.nextLine());
		
		students[1] = new Student();
		System.out.println("1번째 학생정보 입력");
		System.out.print("이름: ");
		students[1].name = sc.nextLine();
		System.out.print("점수: ");
		students[1].score = Integer.parseInt(sc.nextLine());
		
		students[2] = new Student();
		System.out.println("2번째 학생정보 입력");
		System.out.print("이름: ");
		students[2].name = sc.nextLine();
		System.out.print("점수: ");
		students[2].score = Integer.parseInt(sc.nextLine());
		
		System.out.println("총학생수는:" + Student.totalCount);
		System.out.println(String.format("0번째 학생 이름: %s, 점수: %d점", students[0].name,
				students[0].score));
		System.out.println(String.format("1번째 학생 이름: %s, 점수: %d점", students[1].name,
				students[1].score));
		System.out.println(String.format("2번째 학생 이름: %s, 점수: %d점", students[2].name,
				students[2].score));
		
		sc.close();
		
	}

}
