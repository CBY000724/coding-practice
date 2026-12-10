package com.cby.day20260813.classex;
class Cat {
	public String name;
	public int age;
	
	public Cat(String name, int age) {
		this.name = name;
		this.age = age;
		System.out.println(name + "(고양이) 객체가 생성 및 초기화 되었습니다.");
	}
}

public class MainCat {

	public static void main(String[] args) {
		System.out.println("--- MainCat에서 고양이 객체 생성 시작 ---");
		
		Cat luna = new Cat("루나", 4);
		System.out.println("고양이 정보 -> 이름: "+luna.name+", 나이: "+luna.age+"살");
		System.out.println("--- MainCat 실행 종료 ---");

	}

}
