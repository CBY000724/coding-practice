package com.cby.day20260806.loop.preview;
import java.util.Arrays;

public class Loop324_01 {

	public static void main(String[] args) {
		int[] a = {1, 2, 3};
		for(int i = 0
				; i < a.length;i++) {
			a[i] = a[i]+2;
		}
		
		System.out.println(Arrays.toString(a));

	}

}
