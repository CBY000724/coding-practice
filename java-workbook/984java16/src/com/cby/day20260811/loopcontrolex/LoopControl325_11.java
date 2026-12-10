package com.cby.day20260811.loopcontrolex;

public class LoopControl325_11 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		int correct = 0;
		int wrong = 0;
		
		while(true) {
			System.out.print("숫자입력: ");
			int num = Integer.parseInt(sc.nextLine());
			if(num >= 1 && num <= 10) {
				correct++;
			} else {
				wrong++;
			}
			if(correct == 3) {
				System.out.println("종료");
				break;
			}
		}
		System.out.println(String.format("맞춘 회수: %d회, 틀린 회수: %d회",correct,wrong));
		
		sc.close();
		
	}

}
