package com.the.ex;

public class StringFormatEx151_08 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		System.out.println("첫번째 수 입력 >>");
		int a = Integer.parseInt(sc.nextLine());
		System.out.println("두번째 수 입력 >>");
		int b = Integer.parseInt(sc.nextLine());
		int sum = a - b;
		String str1 = String.format("두수의 차는 %d입니다.", sum);
		System.out.println(str1);
		
		sc.close();

	}

}
