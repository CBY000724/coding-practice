package com.cby.day20260803.control.preview;

public class control263_03 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		System.out.print("원 입력: ");
		int a = Integer.parseInt(sc.nextLine());
		int b = a / 500;
		int c = a % 500;
		
		System.out.println(String.format("500원짜리 %d개, 100원짜리 %d개", b, c));
		
		sc.close();

	}

}
