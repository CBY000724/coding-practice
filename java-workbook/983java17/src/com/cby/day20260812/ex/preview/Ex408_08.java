package com.cby.day20260812.ex.preview;

public class Ex408_08 {

	public static void main(String[] args) {
		int sum = 0;
		
		for(int i = 2;i<100;i++) {
			sum = sum + i + i;
		}
		sum = sum + 1 + 100;
		System.out.println(sum);

	}

}
