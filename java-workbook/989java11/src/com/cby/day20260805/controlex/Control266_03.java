package com.cby.day20260805.controlex;

public class Control266_03 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);

		System.out.print("숫자입력: ");
		int input = Integer.parseInt(sc.nextLine());
		
		if(input > 0) {
			System.out.println("양수이다");

		} else if(input == 0) {
			System.out.println("0과 같다");
		} else {
			System.out.println("음수이다");
		}
		System.out.println("종료");
		
		sc.close();

	}

}
