package com.cby.day20260805.loop.preview;

public class Loop303_09 {

	public static void main(String[] args) {
		int a = 2;
		
		System.out.println("시작");
		System.out.println("p1");
		while(a < 5) {
			System.out.println("p2");
			a++;
		}
		System.out.println("p3");
		
		a = 0;
		
		if(a < 5) {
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
