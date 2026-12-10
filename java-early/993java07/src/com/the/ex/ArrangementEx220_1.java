package com.the.ex;

public class ArrangementEx220_1 {

	public static void main(String[] args) {
		int[] a = new int[4];
		a[0] = 5;
		a[1] = 2;
		a[2] = 3;
		
		a[1] = a[1] + 1;
		a[2] = a[0] + a[1];
		a[3] = a[0] + a[1] + a[2];
		
		int sum = a[0] + a[1] + a[2] + a[3];
		sum = sum / 5;
		
		System.out.println(sum);
		
		
		
	}

}
