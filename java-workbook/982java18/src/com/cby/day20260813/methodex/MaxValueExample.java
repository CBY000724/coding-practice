package com.cby.day20260813.methodex;

public class MaxValueExample {
	public static int getMaxValue(int[] arr) {
		int max = arr[0];
		for(int num : arr) {
			if(num > max) {
				max = num;
			}
		}
		return max;
	}

	public static void main(String[] args) {
		int[] numbers = {14, 6, 23, 8, 31};
		int max = MaxValueExample.getMaxValue(numbers);
		System.out.println("Max value: "+max);

	}

}
