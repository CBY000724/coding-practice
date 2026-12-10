package com.cby.day20260818.classex;

public class Students {
	//클래스 필드
	public static int totalCount = 10;
	//인스턴스 필드
	public String name = "이름";
	public String id = "학번";
	public int age = 10;
	public static int getTotalCount() {
		return Students.totalCount;
	}
	public static void setTotalCount(int count) {
		Students.totalCount = count;
	}
	
	public void studentInfo() {
		System.out.println("학번: "+this.id);
		System.out.println("학생이름: "+this.name);
		System.out.println("나이: "+this.age);
	}

	//클래스 초기화 블록/스태틱블록/정적블록
	static {
		System.out.println("정적블록 실행 totalCount를 초기화");
		Students.totalCount = 0;
	}
	//같은 이름으로 여러개의 생성자,메소드를 만들수 있는 방법을 overload 오버로드라한다.
	//생성자 추가
	public Students() {//기본 생성자
		//사용자가 생성자를 만들지 않으면 컴파일러가 자동으로 만들어줌
		this("s/n","기본 생성자",10);
	}
	public Students(String name, int age) {
		this("s/n",name,age);
	}
	//this는 자기자신에 인스턴스 주소
	//this는 생략할수 있고 지역변수랑 이름이 겹치면 생략할수 없다.
	public Students(String id, String name, int age) {
		Students.totalCount++;
		this.id = id;
		this.name = name;
		this.age = age;
	}
	
	}
