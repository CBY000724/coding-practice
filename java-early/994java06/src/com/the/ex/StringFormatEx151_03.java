package com.the.ex;

public class StringFormatEx151_03 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		System.out.println("세로 길이 입력 >>");
		double a = Double.parseDouble(sc.nextLine());
		System.out.println("가로 길이 입력 >>");
		double b = Double.parseDouble(sc.nextLine());
		double extent = a * b;
		String str1 = String.format("사각형의 넓이는 %.3f입니다.", extent);
		System.out.println(str1);
		
		sc.close();

	}

}
