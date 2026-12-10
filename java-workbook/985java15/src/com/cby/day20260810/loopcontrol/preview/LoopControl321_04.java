package com.cby.day20260810.loopcontrol.preview;

public class LoopControl321_04 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		System.out.print("첫번째수 입력: ");
		int a = Integer.parseInt(sc.nextLine());
		System.out.print("두번째수 입력: ");
		int b = Integer.parseInt(sc.nextLine());
		
		for(int i = 0;i<b;i++) {
			System.out.print(a+" ");
			a++;
		}
		
		sc.close();
	}

}
