package com.cby.day20260812.ex.preview;

public class Ex408_03 {

	public static void main(String[] args) {
		int sum = 0;
		
		for(int i = 30;i<=300;i++) {
			if(i % 6 == 0) {
				sum = sum + i;
			}
		}
		System.out.println(sum);

	}

}
