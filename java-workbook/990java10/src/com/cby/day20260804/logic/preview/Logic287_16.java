package com.cby.day20260804.logic.preview;
import java.util.Random;

public class Logic287_16 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		Random random = new Random();
		int num1 = random.nextInt(45) + 1;
		int num2 = random.nextInt(45) + 1;
		int num3 = random.nextInt(45) + 1;
		
		System.out.print("첫번째 숫자 뽑기(1~45): ");
		int a = Integer.parseInt(sc.nextLine());
		System.out.print("두번째 숫자 뽑기(1~45): ");
		int b = Integer.parseInt(sc.nextLine());
		System.out.print("세번째 숫자 뽑기(1~45): ");
		int c = Integer.parseInt(sc.nextLine());
		
		int count = 0;
		
		if (a == num1 || a == num2 || a == num3) {
			count = count + 1;
		}
		if (b == num1 || b == num2 || b == num3) {
			count = count + 1;
		}
		if (c == num1 || c == num2 || c == num3) {
			count = count + 1;
		}
		
		System.out.println(String.format("컴퓨터의 입력 숫자 %d, %d, %d", num1, num2, num3));
		System.out.println(String.format("사용자의 입력 숫자 %d, %d, %d", a, b, c));
		System.out.println(String.format("맞춘 개수: %d개", count));
		
		
		sc.close();
		
	}

}
