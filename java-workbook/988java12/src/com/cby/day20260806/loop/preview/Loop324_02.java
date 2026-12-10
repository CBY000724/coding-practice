package com.cby.day20260806.loop.preview;
import java.util.Arrays;

public class Loop324_02 {

	public static void main(String[] args) {
		int[] a = new int[10];
		
		for(int i = 0; i < a.length;i++) {
			a[i] = (i + 1) * 3;
		}
		
		System.out.println(Arrays.toString(a));

	}

}
