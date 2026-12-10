package com.cby.day20260805.controlex;

public class Control259_12 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		System.out.print("첫번째 숫자 입력: ");
		int a = Integer.parseInt(sc.nextLine());
		System.out.print("두번째 숫자 입력: ");
		int b = Integer.parseInt(sc.nextLine());
		System.out.print("세번째 숫자 입력: ");
		int c = Integer.parseInt(sc.nextLine());
		int max = 0;
		
		if(a > b) {
			max = a;
		} else {
			max = b;
		}
		if(max > c) {
		} else {
			max = c;
		}
		System.out.println(String.format("가장 큰 수는 %d 입니다", max));
		
		sc.close();
		
		
		
		
	}

}
