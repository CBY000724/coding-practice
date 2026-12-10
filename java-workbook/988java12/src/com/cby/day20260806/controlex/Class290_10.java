package com.cby.day20260806.controlex;

public class Class290_10 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);

		System.out.print("성인 or 초중고교생 입력: ");
		String age = sc.nextLine();
		System.out.print("키 입력: ");
		Double a = Double.parseDouble(sc.nextLine());
		System.out.print("몸무게 입력: ");
		Double b = Double.parseDouble(sc.nextLine());
		double c = (b / ((a - 100) * 0.9)) * 100;

		if (age.equals("성인")) {
			if (c < 100) {
				System.out.println("체중 미달");
			} else if (c <= 110) {
				System.out.println("정상");
			} else if (c <= 120) {
				System.out.println("과체중");
			} else if (c <= 150) {
				System.out.println("비만");
			} else {
				System.out.println("고도 비만");
			}
		} else if(age.equals("초중고교생")) {
			if (c < 95) {
				System.out.println("체중 미달");
			} else if(c <= 120) {
				System.out.println("정상");
			} else if(c <= 130) {
				System.out.println("경도 비만");
			} else if(c <= 150) {
				System.out.println("중도 비만");
			} else {
				System.out.println("고도 비만");
			}
		}

		sc.close();

	}

}
