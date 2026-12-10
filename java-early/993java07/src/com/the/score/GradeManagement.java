package com.the.score;

public class GradeManagement {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		Student st1 = new Student();
		Student st2 = new Student();
		Student st3 = new Student();
		Student st4 = new Student();
		
		System.out.println("=======================================");
		System.out.println("\t학생 성적 관리 프로그램");
		System.out.println("=======================================");
		
		//첫번째 학생
		System.out.println("[1/4] 첫 번째 학생 정보를 입력합니다.");
		System.out.print("학생 이름: ");
		st1.name = sc.nextLine();
		System.out.print("성적 점수: ");
		st1.score = Integer.parseInt(sc.nextLine());
		Student.studentCount = Student.studentCount + 1;
		Student.totalScore = Student.totalScore + st1.score;
		
		//두번째 학생
		System.out.println("[2/4] 두 번째 학생 정보를 입력합니다.");
		System.out.print("학생 이름: ");
		st2.name = sc.nextLine();
		System.out.print("성적 점수: ");
		st2.score = Integer.parseInt(sc.nextLine());
		Student.studentCount = Student.studentCount + 1;
		Student.totalScore = Student.totalScore + st2.score;
		
		//세번째 학생
		System.out.println("[3/4] 세 번째 학생 정보를 입력합니다.");
		System.out.print("학생 이름: ");
		st3.name = sc.nextLine();
		System.out.print("성적 점수: ");
		st3.score = Integer.parseInt(sc.nextLine());
		Student.studentCount = Student.studentCount + 1;
		Student.totalScore = Student.totalScore + st3.score;
		
		//네번째 학생
		System.out.println("[4/4] 네 번째 학생 정보를 입력합니다.");
		System.out.print("학생 이름: ");
		st4.name = sc.nextLine();
		System.out.print("성적 점수: ");
		st4.score = Integer.parseInt(sc.nextLine());
		Student.studentCount = Student.studentCount + 1;
		Student.totalScore = Student.totalScore + st4.score;
		
		double totalAverage = (double) Student.totalScore / Student.studentCount;
		
		System.out.println("=======================================");
		System.out.println("\t<< 학생 성적 통계 >>");
		System.out.println("=======================================");
		System.out.println(String.format("1. %s: %d점", st1.name, st1.score));
		System.out.println(String.format("2. %s: %d점", st2.name, st2.score));
		System.out.println(String.format("3. %s: %d점", st3.name, st3.score));
		System.out.println(String.format("4. %s: %d점", st4.name, st4.score));
		System.out.println("---------------------------------------");
		System.out.println(String.format("전체 학생 수: %d명", Student.studentCount));
		System.out.println(String.format("전체 총점: %d점", Student.totalScore));
		System.out.println(String.format("전체 평균: %.1f점", totalAverage));
		System.out.println("=======================================");
		
		sc.close();
		
		
	}

}
