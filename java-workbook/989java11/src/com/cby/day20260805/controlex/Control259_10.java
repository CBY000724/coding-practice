package com.cby.day20260805.controlex;

public class Control259_10 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		System.out.print("숫자 입력: ");
		int a = Integer.parseInt(sc.nextLine());
		
		if(a == 0) {
			a = 0;
		} else {
			a = 1;
		}
		System.out.println(a);
		
		sc.close();

	}

}
