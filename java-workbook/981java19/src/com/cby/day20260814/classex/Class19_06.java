package com.cby.day20260814.classex;
class Hello{
	public static void hello(int a) {
		for(int i = 0;i<a;i++) {
			System.out.println("안녕하세요");
		}
	}
}

public class Class19_06 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		System.out.print("횟수입력: ");
		int count = Integer.parseInt(sc.nextLine());
		
		Hello.hello(count);
		
		sc.close();

	}

}
