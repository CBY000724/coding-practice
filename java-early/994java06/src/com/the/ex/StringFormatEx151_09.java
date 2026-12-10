package com.the.ex;

public class StringFormatEx151_09 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		System.out.println("국어 점수 입력 >>");
		int a = Integer.parseInt(sc.nextLine());
		System.out.println("수학 점수 입력 >>");
		int b= Integer.parseInt(sc.nextLine());
		System.out.println("영어 점수 입력 >>");
		int c = Integer.parseInt(sc.nextLine());
		double avg = (a + b + c) / 3;
		String str1 = String.format("국어:%d 영어:%d 수학:%d 평균:%.2f", a, b, c, avg);
		System.out.println(str1);
		
		sc.close();

	}

}
