package com.cby.day20260803.control.preview;

public class control263_04 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		System.out.print("500원 개수: ");
		int a = Integer.parseInt(sc.nextLine());
		System.out.print("100원 개수: ");
		int b = Integer.parseInt(sc.nextLine());
		int sum = a * 500 + b * 100;
		
		System.out.println(String.format("총 %d원 입니다", sum));
		
		sc.close();

	}

}
