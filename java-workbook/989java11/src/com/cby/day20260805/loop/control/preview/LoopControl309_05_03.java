package com.cby.day20260805.loop.control.preview;

public class LoopControl309_05_03 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		String str = "";
		
		do {
			System.out.print("문자열 입력(종료 입력시 프로그램 종료): ");
			str = sc.nextLine();
		}while(!str.equals("종료"));
		System.out.println("프로그램 종료");
		
		sc.close();

	}

}
