package com.cby.day20260810.loopcontrolex;

public class LoopControl325_02 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		System.out.print("문자열 입력: ");
		String str = sc.nextLine();
		System.out.print("숫자 입력: ");
		int num = Integer.parseInt(sc.nextLine());
		
		for(int i = 0;i < num;i++) {
			System.out.println(str);
		}
		
		sc.close();

	}

}
