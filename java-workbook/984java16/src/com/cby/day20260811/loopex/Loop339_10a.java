package com.cby.day20260811.loopex;
import java.util.Arrays;

public class Loop339_10a {

	public static void main(String[] args) {
		int[] a = {1, 2, 3};
		int[] b = new int[a.length * 2];
		
		for(int i = 0;i<a.length;i++) {
			b[i] = a[i];
			b[b.length - 1 - i] = a[i];
			//b{i + a.length] = a[a.length - i - 1];
		}
		System.out.println(Arrays.toString(b));
	}

}
