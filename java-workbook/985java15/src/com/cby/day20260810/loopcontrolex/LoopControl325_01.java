package com.cby.day20260810.loopcontrolex;

public class LoopControl325_01 {

	public static void main(String[] args) {
		int sum = 0;
		
		for(int i = 1;i<=100;i++) {
			sum = sum + i;
			System.out.println(String.format("%d : %d",i,sum));
			if(sum + i > 100) {
				break;
			}
			
			
		}

	}

}
