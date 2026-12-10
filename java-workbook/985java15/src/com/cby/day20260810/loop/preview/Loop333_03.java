package com.cby.day20260810.loop.preview;

public class Loop333_03 {

	public static void main(String[] args) {
		int[] a = new int[100];
		
		for(int i = 0;i<100;i++) {
			a[i] = i + 1;
			if(i % 2 == 1) {
				continue;
			}
			System.out.println(a[i]);
			
		}
		
	}

}
