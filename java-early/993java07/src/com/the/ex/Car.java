package com.the.ex;

public class Car {
	public String brand;
	public String model;
	public int year;

	public static void main(String[] args) {
		Car car1 = new Car();
		car1.brand = "현대";
		car1.model = "아이오닉 6";
		car1.year = 2020;
		
		Car car2 = new Car();
		car2.brand = "기아";
		car2.model = "쏘렌토";
		car2.year = 2021;
		
		Car car3 = new Car();
		car3.brand = "기아";
		car3.model = "투산";
		car3.year = 1841;
		
		System.out.println(String.format("브랜드: %s, 모델: %s, 연식: %d년형", car1.brand, car1.model, car1.year));
		System.out.println(String.format("브랜드: %s, 모델: %s, 연식: %d년형", car2.brand, car2.model, car2.year));
		System.out.println(String.format("브랜드: %s, 모델: %s, 연식: %d년형", car3.brand, car3.model, car3.year));
	}

}
