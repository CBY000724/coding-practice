package com.cby.day20260810.loop.preview;
import java.util.Arrays;

public class Loop333_10_b {

	public static void main(String[] args) {
		int[] a = {7, 9, 21, 15 ,23};
		int[] b = new int[a.length * 2];
		
		for(int i = 0;i<a.length;i++) {
			b[a.length + i] = a[i];
			b[a.length - 1 - i] = a[i];
		}
		
		System.out.println(Arrays.toString(b));

	}

}
