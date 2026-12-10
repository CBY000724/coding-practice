package com.cby.day20260806.controlex;

public class ClassStart09 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		System.out.print("숫자 입력: ");
		int a = Integer.parseInt(sc.nextLine());
		
		if (a < 0) {
			a = a * -1;
		} else if(a > 0) {
		} else {
			System.out.println(0);
		}
		System.out.println(a);
		
		sc.close();

	}

}
