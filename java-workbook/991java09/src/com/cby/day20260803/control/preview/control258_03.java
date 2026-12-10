package com.cby.day20260803.control.preview;

public class control258_03 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		System.out.print("숫자를 입력하세요: ");
		int num = Integer.parseInt(sc.nextLine());
		
		if (126 % num == 0) {
			System.out.println("126의 약수입니다.");
		} else {
			System.out.println("126의 약수가 아닙니다.");
		}
		
		sc.close();

	}

}
