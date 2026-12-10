package com.cby.day20260803.control.preview;

public class control258_11 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		System.out.print("첫번째 숫자 입력: ");
		int a = Integer.parseInt(sc.nextLine());
		System.out.print("두번째 숫자 입력: ");
		int b = Integer.parseInt(sc.nextLine());
		int sum;
		
		if (a > b) {
			sum = a - b;
		} else {
			sum = b - a;
		}
		System.out.println(sum);
		
		sc.close();

	}

}
