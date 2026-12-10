package com.cby.day20260805.controlex;

public class Control259_04 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		System.out.print("첫번째 숫자 입력: ");
		int a = Integer.parseInt(sc.nextLine());
		System.out.print("두번째 숫자 입력: ");
		int b = Integer.parseInt(sc.nextLine());
		
		if(b % a == 0) {
			System.out.println(String.format("%d은(는) %d의 약수입니다", a, b));
		} else {
			System.out.println(String.format("%d은(는) %d의 약수가 아닙니다", a, b));
		}
		
		sc.close();
	}

}
