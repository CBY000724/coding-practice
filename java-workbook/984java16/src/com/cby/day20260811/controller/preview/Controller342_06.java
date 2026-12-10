package com.cby.day20260811.controller.preview;
import java.util.Random;

public class Controller342_06 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		Random random = new Random();
		
		int score = 0;
		int level = 1;
		
		while(true) {
			if(score >= 3) {
				level = 4;
			} else if(score == 2) {
				level = 3;
			} else if(score == 1) {
				level = 2;
			} else {
				level = 1;
			}
			
			int num1 = random.nextInt(90)+10;
			int num2 = random.nextInt(90)+10;
			
			int sign = random.nextInt(level);
			int answer = 0;
			String mark = "";
			
			if(sign == 0) {
				mark = "+";
				answer = num1 + num2;
			} else if(sign == 1) {
				mark = "-";
				answer = num1 - num2;
			} else if(sign == 2) {
				mark = "*";
				answer = num1 * num2;
			} else if(sign == 3) {
				mark = "/";
				answer = num1 / num2;
			}
			
			System.out.println(String.format("[Level %d] %d %s %d =",level,num1,mark,num2));
			int user = Integer.parseInt(sc.nextLine());
			
			if(user == answer) {
				System.out.println("정답입니다");
				score++;
			} else {
				System.out.println("틀렸습니다. 정답은 "+answer+"입니다");
			}
		}


	}

}
