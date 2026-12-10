package com.cby.day20260810.loop.preview;
import java.util.Arrays;

public class Loop333_10_a {

	public static void main(String[] args) {
		int[] a = {1, 2, 3};
		int[] b = new int[a.length * 2];
		int size = a.length;
		
		for(int i = 0;i<size;i++) {
			b[i] = a[i];
			b[b.length - 1 - i] = a[i];
		}
		System.out.println(Arrays.toString(b));

	}

}
