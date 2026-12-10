package com.cby.day20260810.loopcontrol.preview;

public class LoopControl321_09 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		int sum = 0;
		
		while(true) {
			System.out.print("숫자 입력: ");
			int num = Integer.parseInt(sc.nextLine());
			sum = sum + num;
			if(sum > 100) {
				System.out.println(sum);
				break;
			}
		}
		
		sc.close();

	}

}
