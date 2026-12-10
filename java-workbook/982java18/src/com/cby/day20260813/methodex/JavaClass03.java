package com.cby.day20260813.methodex;

public class JavaClass03 {
	public static void hello() {
		System.out.println("--------------");
		System.out.println("안녕하세요 반가워요");
		System.out.println("--------------");
	}
	public static String hello(String name) {
		System.out.println("--------------");
		System.out.println(name + "님 안녕하세요 반가워요");
		System.out.println("--------------");
		return name+"님이 인사하였습니다";
	}

	public static void main(String[] args) {
		JavaClass03.hello();
		JavaClass03.hello();
		JavaClass03.hello();
		
		String str = JavaClass03.hello("홍길동");
		System.out.println(str);
	}

}
