package com.cby.day20260805.controlex;

public class Control259_09 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		System.out.print("숫자 입력: ");
		int a = Integer.parseInt(sc.nextLine());
		
		if(a > 10) {
			System.out.println("10보다 큰 수");
		} else {
			System.out.println("10보다 작은 수");
		}
		
		sc.close();

	}

}
