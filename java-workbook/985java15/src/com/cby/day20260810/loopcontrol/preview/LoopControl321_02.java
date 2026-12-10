package com.cby.day20260810.loopcontrol.preview;

public class LoopControl321_02 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		System.out.print("문자 입력: ");
		String str = sc.nextLine();
		System.out.print("숫자 입력: ");
		int num = Integer.parseInt(sc.nextLine());
		
		for(int i = 0;i<num;i++) {
			System.out.println(str);
		}
		
		sc.close();

	}

}
