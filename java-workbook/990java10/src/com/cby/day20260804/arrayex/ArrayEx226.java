package com.cby.day20260804.arrayex;

public class ArrayEx226 {

	public static void main(String[] args) {
		int[] tem = new int[9];
		tem[0] = 0;
		tem[1] = 0;
		tem[2] = 0;
		tem[3] = 0;
		tem[4] = 1;
		tem[5] = 3;
		tem[6] = 2;
		tem[7] = 3;
		tem[8] = 1;
		
		int temTotalScore = tem[0] + tem[1] + tem[2] + tem[3] + tem[4] + tem[5] +
				tem[6] + tem[7] + tem[8];
		
		int[] tor = new int[9];
		tor[0] = 0;
		tor[1] = 2;
		tor[2] = 2;
		tor[3] = 0;
		tor[4] = 4;
		tor[5] = 1;
		tor[6] = 0;
		tor[7] = 0;
		tor[8] = 0;

		int torTotalScore = tor[0] + tor[1] + tor[2] + tor[3] + tor[4] +
				tor[5] + tor[6] + tor[7] + tor[8];
		
		System.out.println(String.format("\t  %d  %d  %d  %d  %d  %d  %d  %d  %d"
				+ "  %s",1 , 2, 3, 4, 5, 6, 7, 8, 9, "R"));
		System.out.println(String.format("%s    %d  %d  %d  %d  %d  %d  "
				+ "%d  %d  %d  %d", "템파베이", tem[0], tem[1], tem[2], tem[3], tem[4],
				tem[5], tem[6], tem[7], tem[8], temTotalScore));
		System.out.println(String.format("%s     "
				+ "%d  %d  %d  %d  %d  %d  "
				+ "%d  %d  %d  %d", "토론토", tor[0], tor[1], tor[2], tor[3], tor[4],
				tor[5], tor[6], tor[7], tor[8], torTotalScore));
		
		
		
	}

}
