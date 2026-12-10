package com.cby.day20260804.logic.preview;

import java.util.Random;

public class Logic287_13_14 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		Random random = new Random();

		System.out.print("가위바위보 입력: ");
		String a = sc.nextLine();
		int num = -1;
		int com = random.nextInt(3);

		if (a.equals("가위")) {
			num = 0;
		} else if (a.equals("바위")) {
			num = 1;
		} else if (a.equals("보")) {
			num = 2;
		} else {
			System.out.println("잘못 입력");
		}

		if (num != -1) { // num이 -1이 아닐 때(정상 입력일 때)만 승패 비교 진행
			if (num == com) {
				System.out.println("비겼습니다");
			} else if ((num == 0 && com == 2) || (num == 1 && com == 0) || (num == 2 && com == 1)) {
				System.out.println("이겼습니다");
			} else {
				System.out.println("졌습니다");
			}
		}
		
		sc.close();

	}
}
