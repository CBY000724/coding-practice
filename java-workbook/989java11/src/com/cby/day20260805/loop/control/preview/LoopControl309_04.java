package com.cby.day20260805.loop.control.preview;

public class LoopControl309_04 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		System.out.print("첫번째 숫자 입력: ");
		int a = Integer.parseInt(sc.nextLine());
		System.out.print("두번째 숫자 입력: ");
		int b = Integer.parseInt(sc.nextLine());
		
		for(int i = 0;i < b;i++) {
			System.out.print(a + " ");
			a++;
		}
		System.out.println();
		
		sc.close();

	}

}
