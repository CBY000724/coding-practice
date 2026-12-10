package com.cby.day20260813.exex;

public class Ex413_08 {

	public static void main(String[] args) {
		double sum = 0;
		
		for(int i = 1;i<100;i++) {
			sum = sum + ((double) i / (i + 1));
		}
		System.out.println(sum);
	}

}
