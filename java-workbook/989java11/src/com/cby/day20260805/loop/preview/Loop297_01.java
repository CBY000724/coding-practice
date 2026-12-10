package com.cby.day20260805.loop.preview;

public class Loop297_01 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		System.out.print("숫자 입력:");
		int input = Integer.parseInt(sc.nextLine());
		
		int count = 0;
		while (count < input) {
			System.out.println("count");
			count++;
		} System.out.println("종료");
		
		sc.close();

	}

}
