package com.cby.day20260810.loopcontrol.preview;

public class LoopControl321_05_02 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		String str = "";
		
		while(true) {
			System.out.print("종료 입력시 프로그램 종료");
			str = sc.nextLine();
			if(str.equals("종료")) {
				System.out.print("프로그램 종료");
				break;
			}
		}
		
		sc.close();

	}

}
