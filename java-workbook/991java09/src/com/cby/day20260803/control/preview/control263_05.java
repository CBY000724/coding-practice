package com.cby.day20260803.control.preview;

public class control263_05 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		System.out.print("초 입력: ");
		int a = Integer.parseInt(sc.nextLine());
		int b = a / 3600;
		int c = a % 3600;
		int d = c / 60;
		int e = c % 60;
		
		System.out.println(String.format("%d시간 %d분 %d초", b, d, e));
		
		sc.close();
	}

}
