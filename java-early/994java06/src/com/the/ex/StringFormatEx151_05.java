package com.the.ex;

public class StringFormatEx151_05 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		
		System.out.println("센치미터 입력 >>");
		int a = Integer.parseInt(sc.nextLine());
		int b = a / 100;
		int c = a % 100;
		String str1 = String.format("%d미터 %d센치입니다.", b, c);
		System.out.println(str1);

		sc.close();
	}

}
