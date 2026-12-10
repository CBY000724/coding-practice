package com.cby.day20260806.controlex;

public class Class271_05 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		System.out.print("점수를 입력하세요: ");
		String input = sc.nextLine();
		int score = Integer.parseInt(input);
		if(score >= 90) {
			System.out.println("A학점입니다");
		} else if(score >= 80) {
			System.out.println("B학점입니다");
		} else if(score >= 70) {
			System.out.println("C학점입니다");
		} else if(score >= 60) {
			System.out.println("D학점입니다");
		} else {
			System.out.println("F학점입니다");
		}
		
		sc.close();

	}

}
