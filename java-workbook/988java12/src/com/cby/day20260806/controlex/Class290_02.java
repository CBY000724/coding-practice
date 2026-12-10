package com.cby.day20260806.controlex;

public class Class290_02 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		System.out.print("숫자 입력: ");
		int a = Integer.parseInt(sc.nextLine());
		
		//not연산자 사용
		if(!(a > 14)) {
			System.out.println("색칠 O");
		} else {
			System.out.println("색칠 X");
		}
		
		if(!(a <= 12 || a > 22)) {
			System.out.println("색칠 O");
		} else {
			System.out.println("색칠 X");
		}
		
		if(!(a > 5 && a <= 9)) {
			System.out.println("색칠 O");
		} else {
			System.out.println("색칠 X");
		}
	
		//not연산자 사용 X
		if(a <= 14) {
			System.out.println("색칠 O");
		} else {
			System.out.println("색칠 X");
		}
		
		if(a > 12 && a <= 22) {
			System.out.println("색칠 O");
		} else {
			System.out.println("색칠 X");
		}
		
		if(a <= 5 || a > 9) {
			System.out.println("색칠 O");
		} else {
			System.out.println("색칠 X");
		}
		sc.close();
		
		
	}

}
