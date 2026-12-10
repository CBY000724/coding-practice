package com.cby.day20260813.forpreview;

public class For392_02 {

	public static void main(String[] args) {
		for(int i = 1;i<10;i++) {
			System.out.println(i+"단");
			for(int j = 1;j<10;j++) {
				System.out.println(String.format("%d * %d = %d",i,j,i*j));
			}
		}

	}

}
