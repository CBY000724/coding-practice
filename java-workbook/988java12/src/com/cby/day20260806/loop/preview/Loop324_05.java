package com.cby.day20260806.loop.preview;

public class Loop324_05 {

	public static void main(String[] args) {
		int a[] = {12, 1, 5, 3, 6, 8, 5, 3};
		int sum = 0;
		
		for(int i = 0;i<a.length;i++) {
			if(a[i] % 2 == 0) {
				sum = sum + a[i];
			}
		}
		
//		for(int num : a) {
//			if(num % 2 == 0) {
//				sum = sum + num;
//			}
//		}
		System.out.println(sum);
	}

}
