package com.the.ex;
import java.util.Arrays;
public class ArrangementEx220_2 {

	public static void main(String[] args) {
		int[] a = new int[2];
		a[0] = 5;
		a[1] = 1;
		a[2] = 3;
		
		int[] b = new int[3];
		b[0] = 2;
		b[1] = 4;
		b[2] = 6;
		b[3] = 3;
		
		a[1] = 8;
		b[0] = 1;
		b[3] = a[1] + b[0];
		
		System.out.println(Arrays.toString(a));
		
		
		

	}

}
