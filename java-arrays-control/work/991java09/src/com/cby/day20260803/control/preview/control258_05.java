package com.cby.day20260803.control.preview;

public class control258_05 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		System.out.print("국어 점수: ");
		int a = Integer.parseInt(sc.nextLine());
		System.out.print("영어 점수: ");
		int b = Integer.parseInt(sc.nextLine());
		System.out.print("수학 점수: ");
		int c = Integer.parseInt(sc.nextLine());
		double avg = (a + b + c) / 3.0;
		
		if (avg >= 80) {
			System.out.println("합격");
		} else {
			System.out.println("불합격");
		}
		sc.close();

	}

}
