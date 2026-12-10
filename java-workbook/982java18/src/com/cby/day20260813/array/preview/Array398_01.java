package com.cby.day20260813.array.preview;
import java.util.Arrays;

public class Array398_01 {

	public static void main(String[] args) {
		int[] arr = {6, 5, 1, 8, 7, 4, 2, 3};
		if(arr[0] > arr[1]) {
			int temp;
			temp=arr[0];
			arr[0]=arr[1];
			arr[1]=temp;
		}
		
		System.out.println(Arrays.toString(arr));

	}

}
