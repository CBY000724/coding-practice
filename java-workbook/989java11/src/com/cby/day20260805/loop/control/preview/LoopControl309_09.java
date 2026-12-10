package com.cby.day20260805.loop.control.preview;

public class LoopControl309_09 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		int sum = 0;
		
		
		while(true) {
			System.out.print("숫자입력: ");
			int a = Integer.parseInt(sc.nextLine());
			sum = sum + a;
			if(sum > 100) {
				break;
			}
		}
		System.out.println("100이 넘었습니다. 최종 합계: "+sum);
		
		sc.close();

	}

}
