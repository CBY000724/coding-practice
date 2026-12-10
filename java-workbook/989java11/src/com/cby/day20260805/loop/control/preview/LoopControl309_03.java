package com.cby.day20260805.loop.control.preview;

public class LoopControl309_03 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		System.out.print("첫번째 숫자 입력: ");
		int a = Integer.parseInt(sc.nextLine());
		System.out.print("두번째 숫자 입력: ");
		int b = Integer.parseInt(sc.nextLine());
		int start = 0;
		int end = 0;
		int sum = 0;
		
		if(a < b) {
			start = a;
			end = b;
		} else {
			start = b;
			end = a;
		}
		
		for(int i = start; i <= end;i++) {
			sum = sum + i;
		}
		System.out.println(String.format("%d에서 %d까지의 합은 %d입니다",start, end, sum));
		
		sc.close();
		

	}

}
