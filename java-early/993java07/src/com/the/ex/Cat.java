package com.the.ex;

import com.the.dto.*;

class Member{ //권장하지 않음
	public String name;
	public int age;
	void myPrint() {
		System.out.println("이름:"+name+" 나이:"+age);
	}
}

public class Cat {
	public String name;
	public String color;
	public int age;
	
	
	public static void main(String[] args) {
		Cat cat1 = new Cat();
		cat1.name = "나비";
		cat1.color = "black";
		cat1.age = 5;
		
		Cat cat2 = new Cat();
		cat2.name = "벌";
		cat2.color = "white";
		cat2.age = 6;
		
		System.out.println(String.format("이름: %s, 색: %s, 나이: %d", cat1.name, cat1.color, cat1.age));
		System.out.println(String.format("이름: %s, 색: %s, 나이: %d", cat2.name, cat2.color, cat2.age));
		
		Human h = new Human();
		h.name = "홍길동";
		
		System.out.println(h.name);
		
		Human h2 = new Human();
		h2.name = "홍길동";
		System.out.println(h.name);
		
		Member m = new Member();
		m.name = "멤버 1";
		System.out.println(m.name);
		
		m.myPrint();
	}

}
