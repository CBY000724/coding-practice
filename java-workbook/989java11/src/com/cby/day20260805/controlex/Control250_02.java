package com.cby.day20260805.controlex;

public class Control250_02 {

	public static void main(String[] args) {
		int time = 0;
		Boolean bus = true;

		System.out.println("출발");
		if (time < 10) {
			System.out.println("버스를 기다린다");
			if(bus == true) {
				System.out.println("513번 버스를 탄다");
			} else {
				System.out.println("513번 버스가 아니므로 타지 않는다");
			}
		} else {
			System.out.println("걸어간다");
		} System.out.println("목적지 도착");

	}
}
