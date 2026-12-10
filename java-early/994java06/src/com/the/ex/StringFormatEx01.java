package com.the.ex;

public class StringFormatEx01 {

	public static void main(String[] args) {
		int age = 156;
		String name = "hong";
		double height = 175.3;
		String inf = String.format("나이 : %d, 이름 : %s, 키: %.1f", age, name, height);
		System.out.println(inf);
	}

}
