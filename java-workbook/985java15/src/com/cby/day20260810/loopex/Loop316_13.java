package com.cby.day20260810.loopex;

public class Loop316_13 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		System.out.print("1 ~ 9 사이 숫자 입력: ");
		int num = Integer.parseInt(sc.nextLine());
		
		for(int i = 1;i<10;i++) {
			System.out.println(String.format("%d X %d = %d", num, i, num*i));
		}
		
		sc.close();

	}

}
