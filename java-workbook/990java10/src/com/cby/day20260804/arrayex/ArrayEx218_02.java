package com.cby.day20260804.arrayex;

public class ArrayEx218_02 {

	public static void main(String[] args) {
		int[] numbers1 = {10, 20, 30, 40, 50}; 
		int[] numbers2 = new int[] {10, 20, 30, 40, 50};
		
		int[] numbers = new int[5];
		
		numbers[0] = 10;numbers[1] = 20;
		numbers[2] = 30;numbers[3] = 40;numbers[4] = 50;
		int size = numbers.length; 
		System.out.println(size);
		System.out.println(numbers.length);
		System.out.println(numbers);
		System.out.println(java.util.Arrays.toString(numbers));


	}

}
