package com.cby.day20260806.loop.control.preview;
import java.util.Random;

public class LoopControl309_19 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		Random random = new Random();
		int correct = 0;
		int wrong = 0;
		
		int i = 0;
		while(i<10) {
			System.out.print("주사위 수 선택(1~6): ");
			int a = Integer.parseInt(sc.nextLine());
			
			if(a < 1 || a > 6) {
				System.out.println("1~6 사이의 숫자만 입력");
				continue;
			}
			
			i++;
			
			int com = random.nextInt(6)+1;
			System.out.println(String.format("컴퓨터가 선택한 주사위 수는 %d입니다",com));
			
			if(a == com) {
				System.out.println("맞췄습니다");
				correct++;
			} else {
				wrong++;
			}
			
			System.out.println(String.format("맞춘 횟수: %d회, 틀린 횟수: %d회",correct,wrong));
		}
		
		sc.close();

	}

}
