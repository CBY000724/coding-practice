package com.cby.day20260811.loopcontrolex;

public class LoopControl325_15 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		int a = 0;
		
		for(int i = 0;i<5;i++) {
			System.out.print("수학점수 입력: ");
			int score = Integer.parseInt(sc.nextLine());
			if(score <= 60) {
				a++;
			}
		}
		System.out.println(String.format("60점 이하 점수는 %d개입니다",a));
		
		sc.close();

	}

}
