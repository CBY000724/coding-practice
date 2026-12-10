package com.cby.day20260806.loop.preview;

public class Loop323_05 {

	public static void main(String[] args) {
		int[] arr = {1, 9, 10, 5, 8, 2, 7};
		int max = arr[0];
		int min = arr[0];
		for (int i = 1;i<arr.length;i++) {
			if(arr[i]> max) {
				max = arr[i];
			}
			if(arr[i]<min) {
				min = arr[i];
			}

		}
		System.out.println("배열에서 최댓값: "+max);
		System.out.println("배열에서 최소값: "+min);

	}

}
