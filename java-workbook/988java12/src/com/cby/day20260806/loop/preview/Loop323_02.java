package com.cby.day20260806.loop.preview;

public class Loop323_02 {

	public static void main(String[] args) {
		int[] myArray = {1, 12, 53, 14, 25, 16, 57};
		
		for(int num : myArray) {
			if(num % 2 == 0) {
				System.out.println(num);
			}
		}

	}

}
