package com.cby.day20260806.loop.control.preview;

public class LoopControl309_13 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);

		System.out.print("첫번째 숫자 입력: ");
		int a = Integer.parseInt(sc.nextLine());
		System.out.print("두번째 숫자 입력: ");
		int b = Integer.parseInt(sc.nextLine());
		System.out.print("세번째 숫자 입력: ");
		int c = Integer.parseInt(sc.nextLine());
		
		int max = a; // 0으로하면 음수로 하면 문제가 생기므로 a로 정해둠.
		int min = a;
		
		if(a > b) {
			max = a;
			min = b;
		} else {
			max = b;
			min = a;
		}
		if(c > max) {
			max = c;
		}
		if(c < min) {
			min = c;
		}
		System.out.println(min);
		System.out.println(max);
		
		sc.close();


	}

}
