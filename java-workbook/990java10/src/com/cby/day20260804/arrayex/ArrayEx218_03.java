package com.cby.day20260804.arrayex;

public class ArrayEx218_03 {

	public static void main(String[] args) {
		int[] numbers = {1, 2, 3, 4, 5};

		int num1 = numbers[0];   
		int num2 = numbers[2];  
		System.out.println(num1 + num2);

		numbers[1] = 10;        
		System.out.println(java.util.Arrays.toString(numbers));
		numbers[3] = 8;         
		System.out.println(java.util.Arrays.toString(numbers));
		numbers[0] = num1 + numbers[4];
		System.out.println(java.util.Arrays.toString(numbers));


	}

}
