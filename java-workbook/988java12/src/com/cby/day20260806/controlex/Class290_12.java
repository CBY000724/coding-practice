package com.cby.day20260806.controlex;

public class Class290_12 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);

		System.out.print("첫번째 수 입력: ");
		int a = Integer.parseInt(sc.nextLine());
		System.out.print("연산자 선택(1. + 2. - 3. * 4. /):  ");
		int b = Integer.parseInt(sc.nextLine());
		System.out.print("두번째 수 입력: ");
		int c = Integer.parseInt(sc.nextLine());
		int sum = 0;

		switch (b) {
		case 1:
			sum = a + c;
			System.out.println(String.format("%d+%d=%d입니다", a, c, sum));
			break;
		case 2:
			sum = a - c;
			System.out.println(String.format("%d-%d=%d입니다", a, c, sum));
			break;
		case 3:
			sum = a * c;
			System.out.println(String.format("%d*%d=%d입니다", a, c, sum));
			break;
		case 4:
			if (c == 0) {
				System.out.println("0으로 나눌 수 없습니다");
			} else {
				sum = a / c;
				System.out.println(String.format("%d/%d=%d입니다", a, c, sum));
			}
			break;
		default:
			System.out.println("1 ~ 4사이의 숫자를 입력하세요");
		}
		
		sc.close();
		
	}

}
