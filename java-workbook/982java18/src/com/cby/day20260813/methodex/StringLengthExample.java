package com.cby.day20260813.methodex;

public class StringLengthExample {
	public static int getStringLength(String text) {
		return text.length();
	}

	public static void main(String[] args) {
		String message = "Hello, Java!";
		int length = StringLengthExample.getStringLength(message);
		System.out.println("Length: "+length);
		

	}

}
