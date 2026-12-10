package com.cby.day20260806.loop.control.preview;

public class LoopControl309_17 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		System.out.print("숫자입력: ");
		int num = Integer.parseInt(sc.nextLine());
		
		for(int i = 1;i<=100;i++) {
			System.out.print(i+ "\t");
			if(i % num == 0) {
				System.out.println();
			}
		}
		
		sc.close();

	}

}
