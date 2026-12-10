package com.cby.day20260805.controlex;

public class Control264_05 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		System.out.print("시간 입력(초): ");
		int a = Integer.parseInt(sc.nextLine());
		int h = a / 3600;
		int b = a % 3600;
		int m = a / b;
		int s = a % b;
		
		System.out.println(String.format("%d시간 %d분 %d초", h, m, s));
		
		sc.close();

	}

}
