package com.cby.day20260803.control.preview;

public class control258_02 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		System.out.print("숫자를 입력하세요: ");
		int num = Integer.parseInt(sc.nextLine());
		
		if (num < 0) {
			num = num * (-1);
		}
		
		System.out.println("절대값: "+ num);

		
		sc.close();	
		}
	}


