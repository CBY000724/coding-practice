package com.cby.day20260804.logic.preview;

public class Logic287_08 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		System.out.print("사이즈 입력: ");
		int a = Integer.parseInt(sc.nextLine());
		
		if (a >=90 && a <= 95) {
			System.out.println("S");
		} else if (a > 95 && a <= 100) { // else if (a <= 100) 가능, 앞에껀 자동 적용
			System.out.println("M");
		} else if (a > 100 && a <= 105) { // else if (a <= 105)
			System.out.println("L");
		} else if (a > 105 && a <= 120) { // else if (a <= 120)
			System.out.println("XL");
		} else if (a > 120) { 
			System.out.println("XXL");
		} else {
			System.out.println("잘못된 숫자 입력");
		}
		
		sc.close();
		

	}

}
