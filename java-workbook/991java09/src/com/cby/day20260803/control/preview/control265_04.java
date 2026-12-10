package com.cby.day20260803.control.preview;

public class control265_04 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		System.out.print("첫번째 수 입력: ");
		int a = Integer.parseInt(sc.nextLine());
		System.out.print("두번째 수 입력: ");
		int b = Integer.parseInt(sc.nextLine());
		System.out.print("세번째 수 입력: ");
		int c = Integer.parseInt(sc.nextLine());
		int min;
		
		if (a > b) {
			min = a;
			a = b;
			b = min;
		} 
		if (a > c) {
			min = a;
			a = c;
			c = min;
		}
		if (b > c) {
			min = b;
			b = c;
			c = min;
		}
		System.out.println(String.format("a: %d, b: %d, c: %d", a, b, c));
		
		sc.close();
	}
	

	
	
}
