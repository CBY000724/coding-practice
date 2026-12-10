package com.cby.day20260804.logic.preview;

public class Logic287_10 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);

		System.out.print("초중고교생 or 성인 입력: ");
		String a = sc.nextLine();
		System.out.print("키 입력: ");
		double x = Double.parseDouble(sc.nextLine());
		System.out.print("체중 입력: ");
		double y = Double.parseDouble(sc.nextLine());

		double z = (y / ((x - 100) * 0.9)) * 100;

		if (a.equals("초중고교생")) {
			if (z < 95) {
				System.out.println("체중 미달");
			} else if (z < 120) {
				System.out.println("정상");
			} else if (z < 130) {
				System.out.println("경도 비만");
			} else if (z <= 150) {
				System.out.println("중도 비만");
			} else {
				System.out.println("고도 비만");
			}
		} else if (a.equals("성인")) {
			if (z < 100) {
				System.out.println("체중 미달");
			} else if (z < 110) {
				System.out.println("정상");
			} else if (z < 120) {
				System.out.println("과체중");
			} else if (z <= 150) {
				System.out.println("비만");
			} else {
				System.out.println("고도 비만");
			}

		}
		
		sc.close();

	}
}
