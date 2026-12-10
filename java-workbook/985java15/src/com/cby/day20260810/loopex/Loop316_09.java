package com.cby.day20260810.loopex;

public class Loop316_09 {

	public static void main(String[] args) {
		int a = 5;

		System.out.println("시작");
		System.out.println("p1");
		while (a < 5) {
			System.out.println("p2");
			a++;
		}
		System.out.println("p3");
		a = 0; // 1, 3번일땐 중간에 a값을 5보다 작게 설정해야함
		if (a < 5) {
			System.out.println("p4");
			System.out.println("p5");
		} else {
			System.out.println("p6");
			System.out.println("p7");
		}
		System.out.println("p8");
		System.out.println("p9");
		System.out.println("종료");

	}

}
