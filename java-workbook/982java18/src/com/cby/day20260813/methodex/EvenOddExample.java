package com.cby.day20260813.methodex;

public class EvenOddExample {
	public static boolean isEven(int num) {
		return num % 2 == 0;
	}

	public static void main(String[] args) {
		int number = 7;
		if(EvenOddExample.isEven(number)) {
			System.out.println(number + " is even.");
		} else {
			System.out.println(number + " is odd.");
		}

	}

}
