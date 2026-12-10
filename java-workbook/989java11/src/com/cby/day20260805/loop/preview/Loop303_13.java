package com.cby.day20260805.loop.preview;

public class Loop303_13 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		System.out.print("1~9단 사이 입력: ");
		int a = Integer.parseInt(sc.nextLine());
		
		for(int i = 1;i<10;i++) {
			System.out.println(String.format("%d * %d = %d", a, i, a*i));
		}
		
		sc.close();

	}

}
