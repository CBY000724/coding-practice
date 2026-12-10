package com.cby.day20260805.loop.control.preview;

public class LoopControl309_10 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		int correctCount = 0;
		int sum = 0;
		int wrongCount = 0;
		
		while(true) {
			System.out.print("숫자입력: ");
			int a = Integer.parseInt(sc.nextLine());
			
			if(a >= 1 && a <= 10) {
				correctCount++;
				sum = sum + a;
			} else {
				wrongCount++;
			}
			
			if(correctCount == 3) {
				break;
			}
		}
		
		System.out.println(String.format("제대로 입력한 횟수: %d, 잘못 입력한 횟수: %d,"
				+ "제대로 입력한 수의 총합: %d", correctCount, wrongCount, sum));
		
		sc.close();

	}

}
