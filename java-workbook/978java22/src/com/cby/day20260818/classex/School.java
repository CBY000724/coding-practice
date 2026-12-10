package com.cby.day20260818.classex;

public class School {
	// 클래스 필드(public 추가)
	public static int totalSchools = 0;
	
	// 인스턴스 필드
	public String name;
	public String location;
	
	// 정적 블록
	static {
		System.out.println("학교 클래스가 로드되었습니다!");
	}
	
	// 생성자
	public School(String name, String location) {
		this.name = name;
		this.location = location;
		totalSchools++;
	}
	
	// 클래스 메소드
	public static void printTotalSchools() {
		System.out.println("전체 학교 수: "+totalSchools);
	}
	
	// 인스턴스 메소드
	public void showDetails() {
		System.out.println("학교 이름: "+name +", 위치: "+location);
	}
}
