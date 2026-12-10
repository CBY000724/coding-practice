package com.cby.day20260818.classex;

public class JavaClass08 {
	public static void main(String[] args) {
		int a = 10;
		Integer b = 10;

		a = b;
		b = a;
		
		System.out.println(Integer.MAX_VALUE);
		//System.out.println(a.MAX_VALUE); 불가
		
//		a = null; 불가
		b = null;
	}
}
