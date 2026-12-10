package com.cby.day20260813.array.preview;
import java.util.Arrays;

public class Array398_02 {

	public static void main(String[] args) {
		int arr[] = {5, 6, 1, 8, 7, 4, 2, 3};
		if(arr[1]>arr[2]) {
			int temp;
			temp=arr[1];
			arr[1]=arr[2];
			arr[2]=temp;
		}
		
		System.out.println(Arrays.toString(arr));

	}

}
