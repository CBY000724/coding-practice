package com.cby.day20260805.loop.control.preview;

public class LoopControl309_05_01 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		
		while(true) {
			System.out.print("문자열 입력(종료 입력시 프로그램 끝): ");
			String str = sc.nextLine();
			
			if(str.equals("종료")) {
				System.out.println("프로그램을 종료합니다");
				break;
			}
		}
		
		sc.close();
	}

}
