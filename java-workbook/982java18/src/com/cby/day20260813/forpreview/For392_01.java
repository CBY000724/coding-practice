package com.cby.day20260813.forpreview;

public class For392_01 {

	public static void main(String[] args) {
		for(int i = 3;i<6;i++) {
			for(int j = 6;j<9;j++) {
				System.out.println(""+i+j);
			}
		}
		
		for(int i = 1;i<4;i++) {
			for(int j = 4;j<9;j++) {
				if(j % 2 == 0) {
					System.out.println(""+i+j);
				}
			}
		}
		
		for(int i = 2;i<7;i++) {
			for(int j = 1;j<4;j++) {
				if(i % 2 == 0) {
					System.out.println(""+i+j);
				}
			}
		}

	}

}
