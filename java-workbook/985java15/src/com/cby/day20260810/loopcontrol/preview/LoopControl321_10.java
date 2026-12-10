package com.cby.day20260810.loopcontrol.preview;

public class LoopControl321_10 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		int correct = 0;
		int wrong = 0;
		int sum = 0;
		
		while(correct < 3) {
			System.out.print("숫자 입력: ");
			int num = Integer.parseInt(sc.nextLine());
			if(num >= 1 && num <= 10) {
				correct++;
				sum = sum + num;
			} else {
				wrong++;
			}
			
		}
		System.out.println(String.format("잘못 입력한 횟수: %d, 제대로 입력한 횟수: %d,"
				+ "제대로 입력한 숫자 총합: %d", wrong, correct, sum));
		
		sc.close();
	}

}
