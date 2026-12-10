package com.cby.day20260810.loopex;

public class Loop316_07 {

	public static void main(String[] args) {
		int a = 8;
		
		System.out.println("출발");
		System.out.println("01");
		while(a > 5) {
			System.out.println("02");
			a--;
		}
		System.out.println("03");
		System.out.println("04");
		
		a = 8;
		
		while(a > 5) {
			System.out.println("11");
			a--;
		}
		System.out.println("05");
		
		a = 6;
		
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
