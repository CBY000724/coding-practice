package com.cby.day20260813.array.preview;

import java.util.Arrays;

public class Array398_06 {

	public static void main(String[] args) {
		int arr[] = { 5, 6, 1, 8, 7, 4, 2, 3 };
		for (int i = 0; i < arr.length - 1; i++) {
			if (arr[i] > arr[i + 1]) {
				int temp;
				temp = arr[i];
				arr[i] = arr[i + 1];
				arr[i + 1] = temp;
			}
		}
		for (int i = 0; i < arr.length - 1; i++) {
			if (arr[i] > arr[i + 1]) {
				int temp;
				temp = arr[i];
				arr[i] = arr[i + 1];
				arr[i + 1] = temp;
			}
		}
		System.out.println(Arrays.toString(arr));
	}

}
