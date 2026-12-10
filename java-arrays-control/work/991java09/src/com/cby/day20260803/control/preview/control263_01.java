package com.cby.day20260803.control.preview;

public class control263_01 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		System.out.print("숫자 입력: ");
		int a = Integer.parseInt(sc.nextLine());
		
		if ( a % 2 == 0) {
			System.out.println("짝수입니다");
		} else {
			System.out.println("홀수입니다");
		}
		
		sc.close();
		

	}

}
