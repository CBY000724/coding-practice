package com.the.ex;

public class StringFormatEx02 {

	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		System.out.println("첫번째 정수 입력>>");
		int a = Integer.parseInt(sc.nextLine());
		System.out.println("두번째 정수 입력>>");
		int b = Integer.parseInt(sc.nextLine());
		int c = a / b;
		int d = a % b;
		System.out.println("실행결과: 몫은 "+ c+" 이고, 나머지는 "+d+"이다.");
	}

}
