package com.cby.day20260813.classex;
class Dog {
	public String name;
	public int age;
	public Dog(String name, int age) {
		this.name = name;
		this.age = age;
		System.out.println(name + "(강아지) 객체가 생성 및 초기화되었습니다.");
	}
}


public class MainDog {

	public static void main(String[] args) {
		System.out.println("--- MainDog에서 강아지 객체 생성 시작 ---");
		
		Dog max = new Dog("맥스", 2);
		System.out.println("강아지 정보 -> 이름: "+max.name+", 나이: "+max.age+"살");
		System.out.println("--- MainDog 실행 종료 ---");
		
 
	}

}
