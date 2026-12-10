package com.cby.day20260805.controlex;

public class Control259_06 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		System.out.print("숫자 입력: ");
		int x = Integer.parseInt(sc.nextLine());
		
		if(x <= 5) {
			x = x + 15;
		} else {
			x = x + 5;
		}
		System.out.println(x);
		
		sc.close();

	}

}
