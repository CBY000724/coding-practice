package com.cby.day20260810.loopcontrol.preview;
import java.util.Random;

public class LoopControl321_20 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		Random random = new Random();
		int com = random.nextInt(10) + 1;
		
		int wrong = 0;
		
		System.out.print("숫자를 맞추는 게임입니다. 1부터 10 사이의 숫자를 생각했습니다. "
				+ "5번의 기회가 있습니다. 시작하세요!");
		while(true) {
			System.out.print("숫자 입력: ");
			int user = Integer.parseInt(sc.nextLine());
			
			if(user < 1 || user > 10) {
				System.out.println("1 ~ 10 사이의 숫자만 입력하세요");
				continue;
			}

			if(user > com) {
				System.out.println("더 작은 숫자입니다!");
				wrong++;
			} else if(user < com) {
				System.out.println("더 큰 숫자입니다!");
				wrong++;
			} else {
				System.out.println("정답입니다! 축하합니다!");
				break;
			}
			
			if(wrong == 5) {
				System.out.println(String.format("정답은 %d입니다. 게임을 종료합니다.",com));
				break;
			}
		}
		
		sc.close();
		
		
		
		
	}

}
