package com.cby.day20260806.loop.control.preview;
import java.util.Random;

public class LoopControl309_18 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		Random random = new Random();
		
		int correct = 0;
		int wrong = 0;
		
		
		while(true) {
			System.out.print("동전 앞뒷면 선택(앞면/뒷면): ");
			String user = sc.nextLine();
			
			if(!user.equals("앞면") && !user.equals("뒷면")) {
				System.out.println("앞면 또는 뒷면만 입력해주세요");
				continue;
			}
			
			int coin = random.nextInt(2);
			String coinStr = (coin == 0)?"앞면":"뒷면";
			
			System.out.println("컴퓨터가 던진 동전: "+coinStr);
			
			if(user.equals(coinStr)) {
				correct++;
				System.out.println("맞췄습니다");
			} else {
				wrong++;
				System.out.println("틀렸습니다");
			}
			
			System.out.println(String.format("맞춘 횟수: %d회, 틀린 횟수: %d회",correct,wrong));
			
			if(correct == 3) {
				System.out.println("3번을 맞추어서 게임이 종료됩니다");
				break;
			}
			
			
			
			
		}
		
		sc.close();
		

	}

}

