package com.cby.day20260805.loop.preview;

public class Loop302_04 {

	public static void main(String[] args) {
		int sum = 0;
		
		for(int count = 4;count<=15;count=count+3) {
			System.out.println(count);
			sum = sum + count;
		}
		System.out.println(sum);

	}

}
