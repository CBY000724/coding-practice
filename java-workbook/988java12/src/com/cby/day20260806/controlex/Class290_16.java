package com.cby.day20260806.controlex;

import java.util.Random;

public class Class290_16 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		Random random = new Random();
		int com[] = new int[3];
		com[0] = random.nextInt(45) + 1;
		com[1] = random.nextInt(45) + 1;
		com[2] = random.nextInt(45) + 1;
		
		int user[] = new int[3];
		
		System.out.print("첫번째 숫자 뽑기(1 ~ 45): ");
		user[0] = Integer.parseInt(sc.nextLine());
		System.out.print("두번째 숫자 뽑기(1 ~ 45): ");
		user[1] = Integer.parseInt(sc.nextLine());
		System.out.print("세번째 숫자 뽑기(1 ~ 45): ");
		user[2] = Integer.parseInt(sc.nextLine());
		
		int count = 0;
		
		if(user[0] == com[0]|| user[0] == com[1] || user[0] == com[2]) {
			count = count + 1;
		} 
		if(user[1] == com[0]|| user[1] == com[1] || user[1] == com[2]) {
			count = count + 1;
		}
		if(user[2] == com[0]|| user[2] == com[1] || user[2] == com[2]) {
			count = count + 1;
		}
		
		System.out.println(String.format("컴퓨터의 입력 숫자 %d, %d, %d", com[0], com[1], com[2]));
		System.out.println(String.format("사용자의 입력 숫자 %d, %d, %d", user[0], user[1], user[2]));
		System.out.println(String.format("맞춘 개수: %d개", count));
		
		sc.close();
		
		

	}

}
