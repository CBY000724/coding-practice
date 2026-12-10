package com.cby.day20260806.loop.control.preview;

public class LoopControl309_16 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);

		System.out.print("숫자입력: ");
		int num = Integer.parseInt(sc.nextLine());
		int count = 0;

		for (int i = 1; i <= 1000; i++) {
			if (i % num == 0) {
				count = count + 1;
			}
			

		}
		System.out.println(String.format("1~1000사이의 입력하신 숫자의 배수는 %d개입니다", count));
		
		sc.close();
	}

}
