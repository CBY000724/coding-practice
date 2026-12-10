package com.cby.day20260806.controlex;

public class ClassStart08 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		System.out.print("첫번째 수 입력: ");
		int a = Integer.parseInt(sc.nextLine());
		System.out.print("두번째 수 입력: ");
		int b = Integer.parseInt(sc.nextLine());
		
		if(a > b) {
			System.out.println(String.format("%d이(가) %d보다 크다", a, b));
		} else if(a < b) {
			System.out.println(String.format("%d이(가) %d보다 크다", b, a));
		} else {
			System.out.println(String.format("%d이(가) %d과(와) 같다", a, b));
		}
		
		sc.close();

	}

}
