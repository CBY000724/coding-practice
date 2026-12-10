package com.cby.day20260803.control.preview;

public class control258_12 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		System.out.print("첫번째 숫자 입력: ");
		int a = Integer.parseInt(sc.nextLine());
		System.out.print("두번째 숫자 입력: ");
		int b = Integer.parseInt(sc.nextLine());
		System.out.print("세번째 숫자 입력: ");
		int c = Integer.parseInt(sc.nextLine());
		int max;
		
		if (a > b) {
			max = a;
		} else {
			max = b;
		}
		
		if (c > max) {
			max = c;
		}
		System.out.println("가장 큰 수: " + max);
		
		sc.close();
		
		
	}

}
