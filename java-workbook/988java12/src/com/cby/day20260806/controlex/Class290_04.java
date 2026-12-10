package com.cby.day20260806.controlex;

public class Class290_04 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);

		System.out.print("x 좌표 입력: ");
		int x = Integer.parseInt(sc.nextLine());
		System.out.print("y 좌표 입력: ");
		int y = Integer.parseInt(sc.nextLine());

		if (x == 0 || y == 0) {
			if (x == 0 && y == 0) {
				System.out.println("원점에 위치");
			} else if (x == 0) {
				System.out.println("y축 위에 위치");
			} else {
				System.out.println("x축 위에 위치");
			}
		} else if (x > 0 && y > 0) {
			System.out.println("2번위치");
		} else if (x > 0 && y < 0) {
			System.out.println("3번위치");
		} else if (x < 0 && y < 0) {
			System.out.println("4번위치");
		} else {
			System.out.println("1번위치");
		}
		
		sc.close();

	}
}
