package com.cby.day20260813.methodex;

public class ArraySumExample {
	public static int getArraySum(int[] arr) {
		int sum = 0;
		for (int num : arr) {
			sum += num;
		}
		return sum;
	}

	public static void main(String[] args) {
		int[] numbers = {1, 2, 3, 4, 5};
		int sum = ArraySumExample.getArraySum(numbers);
		System.out.println("Sum: "+sum);

	}

}

