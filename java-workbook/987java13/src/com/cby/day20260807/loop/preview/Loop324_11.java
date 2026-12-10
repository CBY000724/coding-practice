package com.cby.day20260807.loop.preview;

import java.util.Random;

public class Loop324_11 {

	public static void main(String[] args) {
		Random random = new Random();

		int[] dice = new int[7];
		int a = 100;

		for (int i = 0; i < a; i++) {
			int num = random.nextInt(6) + 1;

			dice[num]++;
		}

		System.out.println(String.format("주사위 %d회 던진 결과", a));
		for (int i = 1; i <= 6; i++) {
			System.out.println(i + ": " + dice[i] + "회");
		}
		//System.out.println("1: " + dice[1] + "회");
		//System.out.println("2: " + dice[2] + "회");
		//System.out.println("3: " + dice[3] + "회");
		//System.out.println("4: " + dice[4] + "회");
		//System.out.println("5: " + dice[5] + "회");
		//System.out.println("6: " + dice[6] + "회");

	}

}
