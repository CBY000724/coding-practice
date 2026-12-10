package com.cby.day20260805.loop.preview;

public class Loop303_07 {

	public static void main(String[] args) {
		int a = 6;
		
		System.out.println("출발");
		System.out.println("01");
		for(int i = 0;i<5;i++) {
			System.out.println("02");
		}
		System.out.println("03");
		System.out.println("04");
		for(int i = 0;i<5;i++) {
			System.out.println("11");
		}
		System.out.println("05");
		if(a > 5) {
			System.out.println("06");
		} else {
			System.out.println("07");
			
			System.out.println("08");
		}
		System.out.println("09");
		System.out.println("10");
		System.out.println("도착");
	}

}
