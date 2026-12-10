package com.cby.day20260811.loopcontrolex;
import java.util.Random;

public class LoopControl325_20 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		Random random = new Random();
		int wrong = 0;
		int correct = 0;
		
		
		for(int i = 0; i<10;i++) {
			int com = random.nextInt(6) + 1;
			System.out.print("주사위 수 입력: ");
			int user = Integer.parseInt(sc.nextLine());
			if(com == user) {
				System.out.println("맞췄습니다");
				correct++;
			} else {
				System.out.println("틀렸습니다");
				wrong++;
			}
		}
		System.out.println(String.format("맞춘회수: %d회, 틀린회수: %d회",correct,wrong));
		
		sc.close();

	}

}
