package com.the.ex;

public class StringFormatEx151_10 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		System.out.println("키를 입력하세요 ex)1.53 >>");
		double a = Double.parseDouble(sc.nextLine());
		double b = a * 100;
		String str1 = String.format("당신의 키는 %.0fcm입니다.", b);
		System.out.println(str1);
		
		sc.close();
	}

}
