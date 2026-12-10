package com.cby.day20260803.control.preview;

public class control258_01 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		System.out.print("숫자를 입력하세요: ");
		int input = Integer.parseInt(sc.nextLine());
		int a = 11;
		int b = 14;
		
		if (input == 0) {
			a = 5;
		} else {
			b = a + 3;
		}
		
		System.out.println("a = " + a);
		System.out.println("b = " + b);
		
		sc.close();
		}

	}


