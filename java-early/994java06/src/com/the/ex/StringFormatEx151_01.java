package com.the.ex;

public class StringFormatEx151_01 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);

		System.out.println("3자리 숫자 입력>>");
		int a = Integer.parseInt(sc.nextLine());
		int b = a / 100;
		int c = a % 100 / 10;
		int d = a % 100 % 10;

		String str1 = String.format("%s를 입력하였다면 백의 자리: %s 십의 자리: %s 일의 자리: %s", a, b, c, d);
		System.out.println(str1);
		
		sc.close();

	}

}
