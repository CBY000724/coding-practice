package com.cby.day20260805.controlex;

public class Control259_08 {

	public static void main(String[] args) {
		int a = 20;
		int b = 0;
		
		if(a > 10) {
			a = b;
		} else {
			b = a;
		}
		System.out.println(String.format("%d, %d", a, b));

	}

}
