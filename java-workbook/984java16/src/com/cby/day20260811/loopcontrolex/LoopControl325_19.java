package com.cby.day20260811.loopcontrolex;

import java.util.Random;

public class LoopControl325_19 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		Random random = new Random();

		int correct = 0;
		int wrong = 0;

		while (correct != 3) {
			int coin = random.nextInt(2);

			System.out.print("동전 앞면/뒷면 선택");
			String user = sc.nextLine();
			switch (user) {
			case "앞면":
				if (coin == 0) {
					System.out.println("맞췄습니다");
					correct++;
				} else {
					System.out.println("틀렸습니다");
					wrong++;
				}
				break;
			case "뒷면":
				if (coin == 0) {
					System.out.println("틀렸습니다");
					wrong++;
				} else {
					System.out.println("맞췄습니다");
					correct++;
				}
				break;
			}

		}
		System.out.println(String.format("종료합니다. 맞춘회수 %d회, 틀린회수 %d회", correct, wrong));

		sc.close();

	}

}
