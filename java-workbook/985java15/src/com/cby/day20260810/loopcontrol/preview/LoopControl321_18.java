package com.cby.day20260810.loopcontrol.preview;
import java.util.Random;

public class LoopControl321_18 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		Random random = new Random();
		
		int correct = 0;
		int wrong = 0;
		
		while(true) {
			System.out.print("동전 앞면/뒷면 선택: ");
			String user = sc.nextLine();
			
			if(!user.equals("앞면") && !user.equals("뒷면")) {
				System.out.println("앞면, 뒷면만 입력");
				continue;
			}
			
			int com = random.nextInt(2);
			String comstr = "";
			if (com == 0) {
				comstr = "앞면";
			} else {
				comstr = "뒷면";
			}
			
			if(user.equals(comstr)) {
				System.out.println("맞췄습니다");
				correct++;
			} else {
				System.out.println("틀렸습니다");
				wrong++;
			}
			
			if(correct == 3) {
				System.out.println("게임종료");
				break;
			}
			
		}
		
		System.out.println(String.format("맞춘 회수: %d번, 틀린 회수: %d번", correct, wrong));

		sc.close();

	}

}
