package com.cby.day20260811.loopcontrolex;

public class LoopControl325_17 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);

		System.out.print("숫자 입력: ");
		int number = Integer.parseInt(sc.nextLine());
		int count = 0;
		
		for(int i = 1;i<=1000;i++) {
			if(i % number == 0) {
				count++;
			}
		}
		
		System.out.println(String.format("배수는 %d개 입니다",count));
		
		sc.close();

	}

}
