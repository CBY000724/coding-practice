package com.cby.day20260818.classex;

import java.util.Objects;

public class Human extends Object{
	private int age;
	private String name;
	
	//캡슐화: 외부에서 직접 접근하지 못하게 private로 선언하고
	//메소드를 이용해서 접근하는 방법
	//getter setter 방식을 이용해서 캡슐화구현
	
	// 1. 생성자
	// 2. getter setter
	// 3. toString
	// 4. hashcode and equals
	
	public Human() {

	}
	@Override
	public int hashCode() {// 해쉬를 사용하는 컬랙션에는 반드시 사용해야 문제가 발생하지 않는다.
		return Objects.hash(Integer.valueOf(age), name);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Human other = (Human) obj;
		return age == other.age && Objects.equals(name, other.name);
//		Human h = (Human)obj;
//		return this.age == h.age && this.name.equals(h.name);
	}
	public Human(int age, String name) {
		this.age = age;
		this.name = name;
	}

	public int getAge() {
		return this.age;
	}
	
	public void setAge(int age) {
		if(age < 0) {
			this.age = 0;
			System.out.println("나이는 음수를 넣을수 없습니다");
		}
		this.age = age;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	@Override
	public String toString() {
		return "Human [age=" + age + ", name=" + name + "]";
	}
	
}
