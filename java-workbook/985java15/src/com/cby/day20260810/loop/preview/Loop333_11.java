package com.cby.day20260810.loop.preview;
import java.util.Random;

public class Loop333_11 {

	public static void main(String[] args) {
		Random random = new Random();
		
		int[] dice = new int[7];
		int a = 100;
		
		for(int i = 0; i < a ; i++) {
			int num = random.nextInt(6) + 1;
			
			dice[num]++;
		}
		
		System.out.println(String.format("주사위 %d회 던진 결과",a));
		
		for(int i = 1; i <= 6;i++) {
			System.out.println(String.format("%d : %d회",i,dice[i]));
		}

	}

}
