package com.cby.day20260803.array.preview;
import java.util.Arrays;

public class Arrangement225_2 {

	public static void main(String[] args) {
		int[] a = {1, 2, 3};
		a[0] = a[0] + 2;
		a[1] = a[1] + 2;
		a[2] = a[2] + 2;
		
		System.out.println(Arrays.toString(a));
		System.out.println(a[2]+","+a[1]+","+a[0]);

	}

}
