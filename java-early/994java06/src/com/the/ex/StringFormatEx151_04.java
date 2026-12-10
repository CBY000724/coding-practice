package com.the.ex;

public class StringFormatEx151_04 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		System.out.println("세로 길이 입력 >>");
		double a = Double.parseDouble(sc.nextLine());
		System.out.println("가로 길이 입력 >>");
		double b = Double.parseDouble(sc.nextLine());
		System.out.println("높이 입력 >>");
		double c = Double.parseDouble(sc.nextLine());
		double volume = a * b * c;
		String str1 = String.format("사각기둥의 부피는 %.2f입니다.", volume);
		System.out.println(str1);
		
		sc.close();
		

	}

}
