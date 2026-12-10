package com.the.ex;
import java.util.Arrays;

public class Arrangement229_2 {

	public static void main(String[] args) {
		int[] a = {1, 2, 3};
		a[0] = a[0] + 2;
		a[1] = a[1] + 2;
		a[2] = a[2] + 2;
		
		System.out.println(Arrays.toString(a));
		
		//역순
		System.out.println(String.format("%d %d %d", a[2], a[1], a[0]));
		

	}

}
