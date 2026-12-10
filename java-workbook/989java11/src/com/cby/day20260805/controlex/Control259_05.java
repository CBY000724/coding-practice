package com.cby.day20260805.controlex;

public class Control259_05 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		System.out.print("국어점수 입력: ");
		double a = Double.parseDouble(sc.nextLine());
		System.out.print("영어점수 입력: ");
		double b = Double.parseDouble(sc.nextLine());
		System.out.print("수학점수 입력: ");
		double c = Double.parseDouble(sc.nextLine());
		
		double avg = (a + b + c) / 3;
		
		if(avg >= 80) {
			System.out.println("합격");
		} else {
			System.out.println("불합격");
		}
		
		sc.close();
	}

}
