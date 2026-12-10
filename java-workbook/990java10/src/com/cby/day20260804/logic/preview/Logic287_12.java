package com.cby.day20260804.logic.preview;

public class Logic287_12 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);

		System.out.print("첫번째 숫자 입력: ");
		int num1 = Integer.parseInt(sc.nextLine());
		System.out.print("연산자선택(1. +, 2. -, 3. *, 4. /): ");
		int a = Integer.parseInt(sc.nextLine());
		System.out.print("두번째 숫자 입력: ");
		int num2 = Integer.parseInt(sc.nextLine());
		int sum = 0;

		switch (a) {
		case 1:
			sum = num1 + num2;
			System.out.println(String.format("%d+%d=%d입니다.", num1, num2, sum));
			break;
		case 2:
			sum = num1 - num2;
			System.out.println(String.format("%d-%d=%d입니다.", num1, num2, sum));
			break;
		case 3:
			sum = num1 * num2;
			System.out.println(String.format("%d*%d=%d입니다.", num1, num2, sum));
			break;
		case 4:
			if(num2 == 0) {
				System.out.println("0으로 나눌수 없습니다");
			} else {
			sum = num1 / num2;
			System.out.println(String.format("%d/%d=%d입니다.", num1, num2, sum));
			}
			break;
		default:
			System.out.println("잘못된 숫자 입력");
			break;
		}

		sc.close();

	}

}
