package com.cby.day20260804.logic.preview;

public class Logic287_01_02 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		System.out.print("숫자입력: ");
		int a = Integer.parseInt(sc.nextLine());
		
		if (a <= 12) {
			System.out.println("색칠한 부분입니다");
		} else if(a > 22) {
			System.out.println("색칠한 부분입니다");
		} else {
			System.out.println("색칠한 부분이 아닙니다");
		}
		
		sc.close();
	}

}
