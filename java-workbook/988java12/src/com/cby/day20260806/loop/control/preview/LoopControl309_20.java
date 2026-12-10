package com.cby.day20260806.loop.control.preview;
import java.util.Random;

public class LoopControl309_20 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		Random random = new Random();
		int com = random.nextInt(10)+1;
		int wrong = 0;
		
		int i = 0;
		while(i < 5) {
			System.out.print("숫자 입력(1~10): ");
			int num = Integer.parseInt(sc.nextLine());
			
			if(num < 1 || num > 10) {
				System.out.println("1~10사이의 숫자만 입력하세요");
				continue;
			}
			
			i++;
		
			if(num < com) {
				System.out.println("더 큰 숫자입니다!");
				wrong++;
			} else if(num > com) {
				System.out.println("더 작은 숫자입니다!");
				wrong++;
			} else {
				System.out.println("맞췄습니다. 게임을 종료합니다");
				break;
			}
			if(wrong == 5) {
				System.out.println(String.format("정답은 %d입니다. 게임을 종료합니다",com));
				break;
			}
		}
		
		sc.close();

	}

}
