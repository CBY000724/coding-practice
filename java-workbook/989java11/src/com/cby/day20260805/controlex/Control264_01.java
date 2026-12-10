package com.cby.day20260805.controlex;

public class Control264_01 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		System.out.print("숫자입력: ");
		int a = Integer.parseInt(sc.nextLine());
		
		if(a % 2 == 0) {
			System.out.println("짝수입니다");
		} else {
			System.out.println("홀수입니다");
			
		}
		
		sc.close();

	}

}
