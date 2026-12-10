package com.cby.day20260813.methodex;

public class OverloadingExample {
	public static int add(int a, int b) {
		return a + b;
	}
	public static double add(double a, double b) {
		return a + b;
	}
	public static void main(String[] args) {
		int result1 = OverloadingExample.add(5, 3);
		double result2 = OverloadingExample.add(2.5, 1.5);
		System.out.println("Result 1: "+result1);
		System.out.println("Result 2: "+result2);

	}

}
