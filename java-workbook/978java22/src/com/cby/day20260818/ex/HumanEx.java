package com.cby.day20260818.ex;

import com.cby.day20260818.classex.Human;

public class HumanEx {

	public static void main(String[] args) {
//		Human h = new Human();
//		h.age = 10; private로 선언해서 접근이 불가능
//		h.setAge(20);
//		System.out.println(h.getAge());
//		
//		h.setName("홍길동");
//		System.out.println(h.getName());
//		
//		System.out.println(h);
//		System.out.println(h.toString());
		
		Human h1= new Human(20, "홍길동");
		Human h2= new Human(20, "홍길동");
		System.out.println(h1);
		System.out.println(h2);
		System.out.println(h1 == h2);
		System.out.println(h1.equals(h2));
		
		System.out.println(h1.getAge() == h2.getAge());
		System.out.println(h1.getName() == h2.getName());
		
		System.out.println(h1.equals(h2)); // true
		//h1.equals(h2)가 true를 생성하려면 equals를 재정의 해야한다.
		
		
	}

}
