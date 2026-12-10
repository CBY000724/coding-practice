package com.cby.day20260807.controller.preview;

import java.util.Random;

public class NumberGame {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		Random random = new Random();
		int com = random.nextInt(100) + 1;
		
		int count = 0;

		while (true) {
			System.out.print("숫자 입력: ");
			int user = Integer.parseInt(sc.nextLine());
			
			count++;
			
			if (com > user) {
				System.out.println("더 큰 숫자입니다");
			} else if (com < user) {
				System.out.println("더 작은 숫자입니다");
			} else {
				System.out.println(String.format("정답입니다. 총 도전 횟수: %d",count));
				break;
			}
		}
		
		sc.close();
		
		
		

	}

}
