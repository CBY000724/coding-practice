package com.the.ex;

public class ScannerEx02 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);	
		
		System.out.println("첫번째 숫자 입력>>");
		double a = Double.parseDouble(sc.nextLine());
		
		System.out.println("두번째 숫자 입력>>");
		double b = Double.parseDouble(sc.nextLine());
		
		System.out.println("두번째 숫자 입력>>");
		double c = Double.parseDouble(sc.nextLine());
		
		double sum = a + b +c;
		System.out.println(sum);

	}

}
