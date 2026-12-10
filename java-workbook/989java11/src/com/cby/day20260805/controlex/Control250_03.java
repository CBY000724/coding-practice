package com.cby.day20260805.controlex;

public class Control250_03 {

	public static void main(String[] args) {
		System.out.println("01");

		if (true) {
			System.out.println("02");
			if (true) {
				for (int i = 0; i < 2; i++) {
					System.out.println("04");
				}
			}
			System.out.println("05");
			System.out.println("08");
		} else {
			System.out.println("03");
			if (true) {
				System.out.println("07");
				if (true) {
					for (int a = 0; a < 2; a++) {
						System.out.println("11");
						System.out.println("13");
						System.out.println("12");
						if (true) {
							System.out.println("07");
						}
					}
				}
				System.out.println("12");
			} else {
				System.out.println("06");
			}
			System.out.println("09");
		}
		System.out.println("10");
	}

}
