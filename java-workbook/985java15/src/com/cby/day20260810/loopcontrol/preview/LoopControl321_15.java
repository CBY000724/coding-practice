package com.cby.day20260810.loopcontrol.preview;

public class LoopControl321_15 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		System.out.print("숫자 입력: ");
		int num = Integer.parseInt(sc.nextLine());
		int count = 0;
		
		for(int i = 2;i<num;i++) {
			if(num % i == 0) {
				count++;
				break;
			}
		}
		if(count == 0) {
			System.out.println("소수입니다");
		} else {
			System.out.println("소수가 아닙니다");
		}
		
		sc.close();

	}

}
