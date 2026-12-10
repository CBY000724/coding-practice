package com.cby.day20260811.loopcontrolex;

public class LoopControl325_16 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);

		System.out.print("숫자 입력: ");
		int number = Integer.parseInt(sc.nextLine());
		boolean isPrime = true;

		if (number <= 1) {
			isPrime = false;
		} else {
			for (int i = 2; i < number; i++) {
				if (number % i == 0) {
					isPrime = false;
					break;
				}
			}
		}
		if (isPrime) {
			System.out.println(number + "은 소수");
		} else {
			System.out.println(number + "은 소수가 아님");
		}

		sc.close();

	}

}
