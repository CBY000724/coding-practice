package com.cby.day20260811.loopex;
import java.util.Random;


public class Loop339_11 {

	public static void main(String[] args) {
		Random random = new Random();
		
		int[] dice = new int[7];
		int count = 100;

		
		for(int i = 0;i<count;i++) {
			int num = random.nextInt(6) + 1;
			dice[num]++;
		}
		 

		System.out.println(String.format("주사위 %d회 던진 결과",count));
		
		for(int i = 1;i<=6;i++) {
			System.out.println(String.format("%d : %d회",i,dice[i]));
		}
		

	}

}
