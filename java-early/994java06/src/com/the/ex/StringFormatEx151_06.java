package com.the.ex;

public class StringFormatEx151_06 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		System.out.println("제곱 미터당 잔디 가격 입력 >>");
		int a = Integer.parseInt(sc.nextLine());
		System.out.println("윗변 길이 입력 >>");
		int b = Integer.parseInt(sc.nextLine());
		System.out.println("아랫변 길이 입력 >>");
		int c = Integer.parseInt(sc.nextLine());
		System.out.println("높이 입력 >>");
		int d = Integer.parseInt(sc.nextLine());
		int extent = (b + c) * d / 2 * a;
		String cost = String.format("잔디를 심는 비용은 %d원 입니다.", extent);
		System.out.println(cost);
		
		sc.close();
		

	}

}
