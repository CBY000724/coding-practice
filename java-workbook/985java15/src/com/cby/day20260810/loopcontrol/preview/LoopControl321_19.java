package com.cby.day20260810.loopcontrol.preview;

import java.util.Random;

public class LoopControl321_19 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		Random random = new Random();

		int correct = 0;
		int wrong = 0;
		int count = 0;

		while (count < 10) {
			System.out.print("주사위 수 입력: ");
			int user = Integer.parseInt(sc.nextLine());
			
			if(user > 6 || user < 1) {
				System.out.println("1 ~ 6 사이의 숫자 입력");
				continue;
			}
			
			int com = random.nextInt(6) + 1;

			if (com == user) {
				System.out.println("맞췃습니다");
				correct++;
			} else {
				System.out.println("틀렸습니다");
				wrong++;
			}
			count++;
		}

		System.out.println(String.format("맞춘 회수: %d회, 틀린 회수: %d회", correct, wrong));
		
		sc.close();

	}

}
