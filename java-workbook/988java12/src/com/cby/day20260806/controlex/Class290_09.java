package com.cby.day20260806.controlex;

public class Class290_09 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		System.out.print("java 점수 입력: ");
		int a = Integer.parseInt(sc.nextLine());
		System.out.print("html 점수 입력: ");
		int b = Integer.parseInt(sc.nextLine());
		System.out.print("db 점수 입력: ");
		int c = Integer.parseInt(sc.nextLine());
		double avg = (a + b + c) / 3.0;
		
		if (a > 40 && b > 40 && c > 40 && avg >= 60) {
			System.out.println("합격");
		} else if (a > 40 && b > 40 && c > 40 && avg < 60) {
			System.out.println("불합격");
		} else {
			System.out.println("과락");
		}
		
		sc.close();
		
		

		

	}

}
