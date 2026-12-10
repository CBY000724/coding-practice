package com.cby.day20260804.logic.preview;

public class Logic287_04 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		System.out.print("x 좌표 입력: ");
		int a = Integer.parseInt(sc.nextLine());
		System.out.print("y 좌표 입력: ");
		int b = Integer.parseInt(sc.nextLine());
		
		if (a == 0 || b == 0) {
			if (a == 0 && b == 0) {
				System.out.println("원점에 위치");
			} else if (a == 0) {
				System.out.println("y축 위에 위치");
			} else {
				System.out.println("x축 위에 위치");
		} 
		} else if (a > 0 && b > 0) {
			System.out.println("2번위치");
		} else if (a > 0 && b < 0) {
			System.out.println("3번위치");
		} else if (a < 0 && b < 0) {
			System.out.println("4번위치");
		} else {
			System.out.println("1번위치");
		}
		
		
		sc.close();

	}

}
