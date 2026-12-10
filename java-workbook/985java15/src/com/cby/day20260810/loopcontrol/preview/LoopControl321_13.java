package com.cby.day20260810.loopcontrol.preview;

public class LoopControl321_13 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		System.out.print("첫번째 숫자 입력: ");
		int a = Integer.parseInt(sc.nextLine());
		System.out.print("두번째 숫자 입력: ");
		int b = Integer.parseInt(sc.nextLine());
		System.out.print("세번째 숫자 입력: ");
		int c = Integer.parseInt(sc.nextLine());
		int max = a;
		int min = a;
		
		if(b > max) {
			max = b;
		}
		if(b < min) {
			min = b;
		}
		if(c > max) {
			max = c;
		}
		if(c < min) {
			min = c;
		}
		System.out.println(String.format("가장 큰 수: %d, 가장 작은 수: %d", max, min));
		
		sc.close();

	}

}
