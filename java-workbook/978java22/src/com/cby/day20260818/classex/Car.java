package com.cby.day20260818.classex;

public class Car {
	// 클래스 필드(public 추가)
	public static int totalCars = 0;
	
	// 인스턴스 필드
	public String model;
	public String color;
	
	// 정적 블록
	static {
		System.out.println("자동차 클래스가 로드되었습니다!");
	}
	
	// 생성자
	public Car(String model, String color) {
		this.model = model;
		this.color = color;
		totalCars++;
	}
	// 클래스 메서드
	public static void printTotalCars() {
		System.out.println("전체 자동차 수: "+totalCars);
	}
	// 인스턴스 메서드
	public void showDetails() {
		System.out.println("모델: "+model+"색상: "+color);
	}
	
	
}
