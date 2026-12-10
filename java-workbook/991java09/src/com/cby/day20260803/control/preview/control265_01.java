package com.cby.day20260803.control.preview;

public class control265_01 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		System.out.print("첫번째 수 입력: ");
		int a = Integer.parseInt(sc.nextLine());
		System.out.print("두번째 수 입력: ");
		int b = Integer.parseInt(sc.nextLine());
		
		int Temp = a;
		a = b;
		b = Temp;
		
		System.out.print("a: " + a);
		System.out.print("b: " + b);
		
		sc.close();

	}

}
