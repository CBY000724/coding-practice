package com.cby.day20260811.loopcontrolex;

import java.util.Random;

public class LoopControl325_21 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		Random random = new Random();

		int wrong = 0;
		int com = random.nextInt(10) + 1;

		while (true) {
			System.out.print("숫자 선택(1 ~ 10): ");
			int user = Integer.parseInt(sc.nextLine());

			if (user < 1 || user > 10) {
				System.out.println("1 ~ 10 사이의 숫자만 입력하세요");
				continue;
			}
			if (user == com) {
				System.out.println("정답입니다. 게임을 종료합니다");
				break;
			} else if (user > com) {
				System.out.println("더 작은 숫자입니다");
				wrong++;
			} else {
				System.out.println("더 큰 숫자입니다");
				wrong++;
			}

			if (wrong == 5) {
				System.out.println(String.format("기회를 모두 사용하여 종료됩니다. 정답은 %d입니다.", com));
				break;
			}
		}

		sc.close();

	}

}
