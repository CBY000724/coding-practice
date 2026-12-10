package com.cby.day20260818.classex;

public class Employee {
	// 클래스 필드(public 추가)
	public static int totalEmployees = 0;
	
	// 인스턴스 필드
	public String name;
	public String department;
	
	// 정적 블록
	static {
		System.out.println("직원 클래스가 로드되었습니다!");
	}
	
	// 생성자
	public Employee(String name, String department) {
		this.name = name;
		this.department = department;
		totalEmployees++;
	}
	
	// 클래스 메소드
	public static void printTotalEmployees() {
		System.out.println("전체 직원 수: "+totalEmployees);
	}
	
	// 인스턴스 메소드
	public void showInfo() {
		System.out.println("직원 이름: "+name+", 부서: "+department);
	}
}
